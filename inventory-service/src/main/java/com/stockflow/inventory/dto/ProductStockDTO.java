package com.stockflow.inventory.dto;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3 - Product Stock Analytics
 * Developed by Inderjeet Singh Gharu
 */

public record ProductStockDTO(
        Long productId,
        String productName,
        long totalStockIn,
        long totalStockOut,
        long availableStock,
        String stockStatus) {
}