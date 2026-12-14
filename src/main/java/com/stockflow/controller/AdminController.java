package com.stockflow.controller;

import com.stockflow.dto.InventoryAnalyticsDTO;
import com.stockflow.service.AdminService;
import com.stockflow.service.AdminInventoryAnalyticsService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.client.RestClientException;

import java.util.List;

/*
 * StockFlow Admin Dashboard and User Management
 * Developed by Inderjeet Singh Gharu
 * CPAN-228 - Project Deliverable 2 and 3
 */

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    private final AdminInventoryAnalyticsService analyticsService;

    public AdminController(
            AdminService adminService,
            AdminInventoryAnalyticsService analyticsService) {

        this.adminService = adminService;
        this.analyticsService = analyticsService;
    }

    // Redirect to admin dashboard
    @GetMapping
    public String adminHome() {

        return "redirect:/admin/dashboard";
    }

    // Display admin dashboard with live inventory analytics
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        // Existing Deliverable 2 database statistics
        model.addAttribute(
                "statistics",
                adminService.getDashboardStatistics());

        // Deliverable 3 - Live microservice analytics
        try {

            InventoryAnalyticsDTO analytics = analyticsService.getInventoryAnalytics();

            model.addAttribute(
                    "analytics", analytics);

            model.addAttribute(
                    "serviceOnline", true);

            model.addAttribute(
                    "inventoryStatusMessage",
                    "Inventory microservice is online. "
                            + "Displaying live inventory analytics.");

        } catch (RestClientException exception) {

            model.addAttribute(
                    "analytics",
                    new InventoryAnalyticsDTO(
                            0, 0, 0, 0, 0, 0, 0,
                            List.of()));

            model.addAttribute(
                    "serviceOnline", false);

            model.addAttribute(
                    "inventoryStatusMessage",
                    "Inventory analytics are currently unavailable. "
                            + "Other admin features remain operational.");
        }

        return "admin/dashboard";
    }

    // Display product management page
    @GetMapping("/products")
    public String manageProducts(Model model) {

        model.addAttribute(
                "products",
                adminService.getAllProducts());

        return "admin/products";
    }

    // Display user management page
    @GetMapping("/users")
    public String manageUsers(Model model) {

        model.addAttribute(
                "users",
                adminService.getAllUsers());

        return "admin/users";
    }

    // Display edit user form
    @GetMapping("/users/edit/{id}")
    public String editUser(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            model.addAttribute(
                    "account",
                    adminService.getUserById(id));

            model.addAttribute(
                    "roles",
                    List.of("ADMIN", "STAFF", "VIEWER"));

            return "admin/edit-user";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/users";
        }
    }

    // Save updated user role and account status
    @PostMapping("/users/update/{id}")
    public String updateUser(
            @PathVariable Long id,
            @RequestParam String role,
            @RequestParam boolean enabled,
            RedirectAttributes redirectAttributes) {

        try {

            adminService.updateUserAccount(
                    id,
                    role,
                    enabled);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "User account updated successfully.");

            return "redirect:/admin/users";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage());

            return "redirect:/admin/users/edit/" + id;
        }
    }
}