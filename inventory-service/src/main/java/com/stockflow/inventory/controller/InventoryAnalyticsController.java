package com.stockflow.inventory.controller;

import com.stockflow.inventory.dto.InventoryAnalyticsDTO;
import com.stockflow.inventory.service.InventoryAnalyticsService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3 - Advanced Inventory Analytics REST API
 * Developed by Inderjeet Singh Gharu
 */

@RestController
@RequestMapping("/api/inventory/analytics")
public class InventoryAnalyticsController {

    private final InventoryAnalyticsService analyticsService;

    public InventoryAnalyticsController(
            InventoryAnalyticsService analyticsService) {

        this.analyticsService = analyticsService;
    }

    // GET - Retrieve advanced inventory analytics
    @GetMapping
    public InventoryAnalyticsDTO getInventoryAnalytics() {

        return analyticsService.getInventoryAnalytics();
    }
}