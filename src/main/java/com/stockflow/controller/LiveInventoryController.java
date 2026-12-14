package com.stockflow.controller;

import com.stockflow.dto.InventoryMovementDTO;
import com.stockflow.dto.InventorySummaryDTO;
import com.stockflow.service.InventoryMicroserviceService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Developer: Abhinass Singh
 * CPAN-228 - Deliverable 3
 * Live Inventory and Stock Management
 */
@Controller
@RequestMapping("/inventory/live")
public class LiveInventoryController {

    private final InventoryMicroserviceService inventoryService;

    public LiveInventoryController(
            InventoryMicroserviceService inventoryService) {

        this.inventoryService = inventoryService;
    }

    // Display live inventory dashboard
    @GetMapping
    public String showLiveInventory(Model model) {

        try {

            List<InventoryMovementDTO> movements =
                    inventoryService.getAllMovements();

            InventorySummaryDTO summary =
                    inventoryService.calculateSummary(movements);

            model.addAttribute("movements", movements);
            model.addAttribute("summary", summary);
            model.addAttribute("serviceOnline", true);

            model.addAttribute(
                    "statusMessage",
                    "Inventory microservice is online. "
                    + "Displaying live inventory data."
            );

        } catch (RestClientException ex) {

            model.addAttribute("movements", List.of());

            model.addAttribute(
                    "summary",
                    new InventorySummaryDTO()
            );

            model.addAttribute("serviceOnline", false);

            model.addAttribute(
                    "statusMessage",
                    "Inventory microservice is currently "
                    + "unavailable. Please try again later."
            );
        }

        model.addAttribute(
                "movement",
                new InventoryMovementDTO()
        );

        return "live-inventory";
    }

    // Submit Stock IN or Stock OUT
    @PostMapping("/movement")
    public String createMovement(
            @ModelAttribute InventoryMovementDTO movement,
            RedirectAttributes redirectAttributes) {

        // Validate product ID
        if (movement.getProductId() == null
                || movement.getProductId() <= 0) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Please enter a valid product ID."
            );

            return "redirect:/inventory/live";
        }

        // Validate product name
        if (movement.getProductName() == null
                || movement.getProductName().isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Product name is required."
            );

            return "redirect:/inventory/live";
        }

        // Validate quantity
        if (movement.getQuantity() == null
                || movement.getQuantity() <= 0) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Quantity must be greater than zero."
            );

            return "redirect:/inventory/live";
        }

        // Validate movement type
        if (!"IN".equals(movement.getMovementType())
                && !"OUT".equals(movement.getMovementType())) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Please select Stock IN or Stock OUT."
            );

            return "redirect:/inventory/live";
        }

        try {

            // Prevent client-supplied ID and date
            movement.setId(null);
            movement.setMovementDate(null);

            movement.setProductName(
                    movement.getProductName().trim()
            );

            // Send POST request to microservice
            inventoryService.createMovement(movement);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Stock " + movement.getMovementType()
                    + " recorded successfully!"
            );

        } catch (HttpClientErrorException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Stock movement was rejected. "
                    + "Please check the entered information "
                    + "and available stock."
            );

        } catch (RestClientException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Unable to confirm the stock movement. "
                    + "Check the inventory records before retrying."
            );
        }

        return "redirect:/inventory/live";
    }
}