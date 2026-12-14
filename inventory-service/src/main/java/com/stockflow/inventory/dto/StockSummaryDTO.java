package com.stockflow.inventory.dto;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3 - Custom Stock Summary DTO
 * Developed by Inderjeet Singh Gharu
 */

public record StockSummaryDTO(
        Long productId,
        long totalStockIn,
        long totalStockOut,
        long availableStock) {
}