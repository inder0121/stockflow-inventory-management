package com.stockflow.service;

import com.stockflow.dto.InventoryMovementDTO;
import com.stockflow.dto.InventorySummaryDTO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Developer: Abhinass Singh
 * CPAN-228 - Deliverable 3
 * Inventory Microservice Integration
 */
@Service
public class InventoryMicroserviceService {

    private final RestTemplate restTemplate;

    @Value("${inventory.service.url:http://localhost:8081/api/inventory}")
    private String inventoryApiUrl;

    public InventoryMicroserviceService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Retrieve live inventory movements
    public List<InventoryMovementDTO> getAllMovements() {

        InventoryMovementDTO[] movements =
                restTemplate.getForObject(
                        inventoryApiUrl,
                        InventoryMovementDTO[].class
                );

        return movements == null
                ? List.of()
                : Arrays.asList(movements);
    }

    // Check whether the microservice is available
    public boolean isServiceAvailable() {

        try {
            getAllMovements();
            return true;

        } catch (RestClientException ex) {
            return false;
        }
    }

    // Send a new stock movement to the microservice
    public InventoryMovementDTO createMovement(
            InventoryMovementDTO movement) {

        return restTemplate.postForObject(
                inventoryApiUrl,
                movement,
                InventoryMovementDTO.class
        );
    }

    // Calculate dashboard statistics from live data
    public InventorySummaryDTO calculateSummary(
            List<InventoryMovementDTO> movements) {

        InventorySummaryDTO summary =
                new InventorySummaryDTO();

        long totalProducts = movements.stream()
                .map(InventoryMovementDTO::getProductId)
                .filter(Objects::nonNull)
                .distinct()
                .count();

        long totalStockIn = movements.stream()
                .filter(m -> "IN".equalsIgnoreCase(
                        m.getMovementType()))
                .map(InventoryMovementDTO::getQuantity)
                .filter(Objects::nonNull)
                .mapToLong(Integer::longValue)
                .sum();

        long totalStockOut = movements.stream()
                .filter(m -> "OUT".equalsIgnoreCase(
                        m.getMovementType()))
                .map(InventoryMovementDTO::getQuantity)
                .filter(Objects::nonNull)
                .mapToLong(Integer::longValue)
                .sum();

        summary.setTotalProducts(totalProducts);
        summary.setTotalStockIn(totalStockIn);
        summary.setTotalStockOut(totalStockOut);
        summary.setAvailableStock(
                totalStockIn - totalStockOut
        );

        return summary;
    }
}