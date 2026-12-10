package com.stockflow.inventory.controller;

import com.stockflow.inventory.model.InventoryMovement;
import com.stockflow.inventory.service.InventoryMovementService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3
 * Developed by Harpreet Kaur
 */

@RestController
@RequestMapping("/api/inventory")
public class InventoryMovementController {

    private final InventoryMovementService service;

    public InventoryMovementController(
            InventoryMovementService service) {
        this.service = service;
    }

    // GET - Retrieve all inventory movements
    @GetMapping
    public List<InventoryMovement> getAllMovements() {
        return service.getAllMovements();
    }

    // GET - Retrieve a movement by ID
    @GetMapping("/{id}")
    public InventoryMovement getMovementById(
            @PathVariable Long id) {
        return service.getMovementById(id);
    }

    // POST - Create a new inventory movement
    @PostMapping
    public ResponseEntity<InventoryMovement> createMovement(
            @Valid @RequestBody InventoryMovement movement) {

        InventoryMovement saved = service.createMovement(movement);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // PUT - Update an existing inventory movement
    @PutMapping("/{id}")
    public InventoryMovement updateMovement(
            @PathVariable Long id,
            @Valid @RequestBody InventoryMovement movement) {

        return service.updateMovement(id, movement);
    }

    // DELETE - Remove an inventory movement
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovement(
            @PathVariable Long id) {

        service.deleteMovement(id);

        return ResponseEntity.noContent().build();
    }

    // GET - Retrieve movements for a specific product
    @GetMapping("/product/{productId}")
    public List<InventoryMovement> getMovementsByProduct(
            @PathVariable Long productId) {

        return service.getMovementsByProduct(productId);
    }

    // Custom endpoint - Calculate available stock
    @GetMapping("/stock/{productId}")
    public Map<String, Long> calculateStock(
            @PathVariable Long productId) {

        long stockIn = service.calculateTotalStockIn(productId);
        long stockOut = service.calculateTotalStockOut(productId);

        return Map.of(
                "productId", productId,
                "totalStockIn", stockIn,
                "totalStockOut", stockOut,
                "availableStock", stockIn - stockOut
        );
    }
}