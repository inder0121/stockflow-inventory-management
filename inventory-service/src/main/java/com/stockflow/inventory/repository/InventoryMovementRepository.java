package com.stockflow.inventory.repository;

import com.stockflow.inventory.model.InventoryMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3
 * Developed by Harpreet Kaur
 */

@Repository
public interface InventoryMovementRepository
        extends JpaRepository<InventoryMovement, Long> {

    List<InventoryMovement> findByProductId(Long productId);

    List<InventoryMovement> findByMovementType(String movementType);

    List<InventoryMovement> findByProductIdAndMovementType(
            Long productId, String movementType);
}