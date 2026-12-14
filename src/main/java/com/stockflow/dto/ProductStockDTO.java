package com.stockflow.dto;

/*
 * StockFlow Main Application
 * Deliverable 3 - Product Stock Analytics DTO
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