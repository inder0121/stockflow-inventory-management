package com.stockflow.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * StockFlow Inventory Microservice
 * Deliverable 3
 * Developed by Harpreet Kaur
 */

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            InventoryServiceApplication.class, args
        );
    }
}