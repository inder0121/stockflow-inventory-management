package com.stockflow.inventory.dto;

import java.util.List;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3 - Advanced Inventory Analytics
 * Developed by Inderjeet Singh Gharu
 */

public record InventoryAnalyticsDTO(
        long totalProducts,
        long totalMovements,
        long totalStockIn,
        long totalStockOut,
        long availableStock,
        long lowStockProducts,
        long outOfStockProducts,
        List<ProductStockDTO> products) {
}