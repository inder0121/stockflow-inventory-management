package com.stockflow.inventory.service;

import com.stockflow.inventory.model.InventoryMovement;
import com.stockflow.inventory.repository.InventoryMovementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.time.LocalDateTime;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3
 * Developed by Harpreet Kaur
 */

@Service
@Transactional
public class InventoryMovementService {

    private final InventoryMovementRepository repository;

    public InventoryMovementService(
            InventoryMovementRepository repository) {
        this.repository = repository;
    }

    // Retrieve all inventory movements
    public List<InventoryMovement> getAllMovements() {
        return repository.findAll();
    }

    // Retrieve a movement by ID
    public InventoryMovement getMovementById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Inventory movement not found"));
    }

    // Create a new inventory movement
    public InventoryMovement createMovement(
            InventoryMovement movement) {

        movement.setId(null);

        if (movement.getMovementDate() == null) {
            movement.setMovementDate(LocalDateTime.now());
        }

        return repository.save(movement);
    }

    // Update an existing inventory movement
    public InventoryMovement updateMovement(
            Long id, InventoryMovement updatedMovement) {

        InventoryMovement existing = getMovementById(id);

        existing.setProductId(updatedMovement.getProductId());
        existing.setProductName(updatedMovement.getProductName());
        existing.setMovementType(updatedMovement.getMovementType());
        existing.setQuantity(updatedMovement.getQuantity());
        existing.setDescription(updatedMovement.getDescription());

        return repository.save(existing);
    }

    // Delete an inventory movement
    public void deleteMovement(Long id) {
        InventoryMovement movement = getMovementById(id);
        repository.delete(movement);
    }

    // Retrieve movements for a specific product
    public List<InventoryMovement> getMovementsByProduct(
            Long productId) {
        return repository.findByProductId(productId);
    }

    // Custom calculation: incoming stock
    public long calculateTotalStockIn(Long productId) {
        return repository
                .findByProductIdAndMovementType(productId, "IN")
                .stream()
                .mapToLong(InventoryMovement::getQuantity)
                .sum();
    }

    // Custom calculation: outgoing stock
    public long calculateTotalStockOut(Long productId) {
        return repository
                .findByProductIdAndMovementType(productId, "OUT")
                .stream()
                .mapToLong(InventoryMovement::getQuantity)
                .sum();
    }

    // Custom calculation: available stock
    public long calculateAvailableStock(Long productId) {
        return calculateTotalStockIn(productId)
                - calculateTotalStockOut(productId);
    }
}