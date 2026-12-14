package com.stockflow.dto;

/**
 * Developer: Abhinass Singh
 * CPAN-228 - Deliverable 3
 * Inventory Dashboard Summary
 */
public class InventorySummaryDTO {

    private long totalProducts;
    private long totalStockIn;
    private long totalStockOut;
    private long availableStock;

    public InventorySummaryDTO() {
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalStockIn() {
        return totalStockIn;
    }

    public void setTotalStockIn(long totalStockIn) {
        this.totalStockIn = totalStockIn;
    }

    public long getTotalStockOut() {
        return totalStockOut;
    }

    public void setTotalStockOut(long totalStockOut) {
        this.totalStockOut = totalStockOut;
    }

    public long getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(long availableStock) {
        this.availableStock = availableStock;
    }
}