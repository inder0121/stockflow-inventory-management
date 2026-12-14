package com.stockflow.service;

import com.stockflow.dto.InventoryAnalyticsDTO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

/*
 * StockFlow Main Application
 * Deliverable 3 - Admin Inventory Analytics Integration
 * Developed by Inderjeet Singh Gharu
 */

@Service
public class AdminInventoryAnalyticsService {

    private final RestTemplate restTemplate;

    @Value("${inventory.service.url:http://localhost:8081/api/inventory}")
    private String inventoryApiUrl;

    public AdminInventoryAnalyticsService(
            RestTemplate restTemplate) {

        this.restTemplate = restTemplate;
    }

    // Retrieve advanced analytics from the microservice
    public InventoryAnalyticsDTO getInventoryAnalytics() {

        String analyticsUrl = inventoryApiUrl + "/analytics";

        InventoryAnalyticsDTO analytics = restTemplate.getForObject(
                analyticsUrl,
                InventoryAnalyticsDTO.class);

        if (analytics == null) {
            throw new RestClientException(
                    "Inventory analytics response is empty.");
        }

        return analytics;
    }
}