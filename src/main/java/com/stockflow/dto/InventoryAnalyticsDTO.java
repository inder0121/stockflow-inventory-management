package com.stockflow.dto;

import java.util.List;

/*
 * StockFlow Main Application
 * Deliverable 3 - Inventory Analytics DTO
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