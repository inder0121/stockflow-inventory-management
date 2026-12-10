package com.stockflow.inventory.config;

import com.stockflow.inventory.model.InventoryMovement;
import com.stockflow.inventory.repository.InventoryMovementRepository;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3
 * Developed by Harpreet Kaur
 */

@Component
public class DataLoader implements ApplicationRunner {

    private final InventoryMovementRepository repository;

    public DataLoader(
            InventoryMovementRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (repository.count() == 0) {

            repository.saveAll(List.of(

                createMovement(
                    1L, "Laptop", "IN", 100,
                    "Initial laptop stock"),

                createMovement(
                    1L, "Laptop", "OUT", 25,
                    "Customer orders"),

                createMovement(
                    2L, "Wireless Mouse", "IN", 150,
                    "Supplier delivery"),

                createMovement(
                    2L, "Wireless Mouse", "OUT", 40,
                    "Products sold"),

                createMovement(
                    3L, "Keyboard", "IN", 80,
                    "Initial keyboard stock"),

                createMovement(
                    3L, "Keyboard", "OUT", 20,
                    "Customer orders"),

                createMovement(
                    4L, "Monitor", "IN", 50,
                    "Warehouse delivery"),

                createMovement(
                    4L, "Monitor", "OUT", 15,
                    "Products sold"),

                createMovement(
                    5L, "USB Cable", "IN", 200,
                    "Supplier delivery"),

                createMovement(
                    5L, "USB Cable", "OUT", 60,
                    "Customer orders")
            ));

            System.out.println(
                "StockFlow inventory sample data loaded successfully."
            );
        }
    }

    private InventoryMovement createMovement(
            Long productId,
            String productName,
            String movementType,
            Integer quantity,
            String description) {

        InventoryMovement movement = new InventoryMovement();

        movement.setProductId(productId);
        movement.setProductName(productName);
        movement.setMovementType(movementType);
        movement.setQuantity(quantity);
        movement.setDescription(description);
        movement.setMovementDate(LocalDateTime.now());

        return movement;
    }
}