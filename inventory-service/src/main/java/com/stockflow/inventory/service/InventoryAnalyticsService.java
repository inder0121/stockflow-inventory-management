package com.stockflow.inventory.service;

import com.stockflow.inventory.dto.InventoryAnalyticsDTO;
import com.stockflow.inventory.dto.ProductStockDTO;
import com.stockflow.inventory.model.InventoryMovement;
import com.stockflow.inventory.repository.InventoryMovementRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3 - Advanced Inventory Analytics
 * Developed by Inderjeet Singh Gharu
 */

@Service
@Transactional(readOnly = true)
public class InventoryAnalyticsService {

    private static final long LOW_STOCK_THRESHOLD = 50;

    private final InventoryMovementRepository repository;

    public InventoryAnalyticsService(
            InventoryMovementRepository repository) {

        this.repository = repository;
    }

    public InventoryAnalyticsDTO getInventoryAnalytics() {

        List<InventoryMovement> movements = repository.findAll();

        // Group inventory movements by product ID
        Map<Long, List<InventoryMovement>> groupedProducts = movements.stream()
                .collect(Collectors.groupingBy(
                        InventoryMovement::getProductId));

        List<ProductStockDTO> productStocks = new ArrayList<>();

        // Calculate inventory statistics for each product
        for (Map.Entry<Long, List<InventoryMovement>> entry : groupedProducts.entrySet()) {

            Long productId = entry.getKey();

            List<InventoryMovement> productMovements = entry.getValue();

            String productName = productMovements.stream()
                    .max(Comparator.comparing(
                            InventoryMovement::getMovementDate)
                            .thenComparing(
                                    InventoryMovement::getId))
                    .orElseThrow()
                    .getProductName();

            long stockIn = productMovements.stream()
                    .filter(movement -> "IN".equals(movement.getMovementType()))
                    .mapToLong(InventoryMovement::getQuantity)
                    .sum();

            long stockOut = productMovements.stream()
                    .filter(movement -> "OUT".equals(movement.getMovementType()))
                    .mapToLong(InventoryMovement::getQuantity)
                    .sum();

            long availableStock = stockIn - stockOut;

            String stockStatus;

            if (availableStock <= 0) {
                stockStatus = "OUT_OF_STOCK";
            } else if (availableStock <= LOW_STOCK_THRESHOLD) {
                stockStatus = "LOW_STOCK";
            } else {
                stockStatus = "IN_STOCK";
            }

            productStocks.add(new ProductStockDTO(
                    productId,
                    productName,
                    stockIn,
                    stockOut,
                    availableStock,
                    stockStatus));
        }

        // Sort products by available stock
        productStocks.sort(
                Comparator.comparingLong(
                        ProductStockDTO::availableStock)
                        .thenComparing(ProductStockDTO::productId));

        // Calculate overall inventory totals
        long totalStockIn = productStocks.stream()
                .mapToLong(ProductStockDTO::totalStockIn)
                .sum();

        long totalStockOut = productStocks.stream()
                .mapToLong(ProductStockDTO::totalStockOut)
                .sum();

        long availableStock = totalStockIn - totalStockOut;

        long lowStockProducts = productStocks.stream()
                .filter(product -> "LOW_STOCK".equals(product.stockStatus()))
                .count();

        long outOfStockProducts = productStocks.stream()
                .filter(product -> "OUT_OF_STOCK".equals(product.stockStatus()))
                .count();

        return new InventoryAnalyticsDTO(
                productStocks.size(),
                movements.size(),
                totalStockIn,
                totalStockOut,
                availableStock,
                lowStockProducts,
                outOfStockProducts,
                productStocks);
    }
}