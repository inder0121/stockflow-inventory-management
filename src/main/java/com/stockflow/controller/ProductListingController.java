package com.stockflow.controller;

import com.stockflow.model.Product;
import com.stockflow.service.ProductService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class ProductListingController {

    private final ProductService productService;

    public ProductListingController(ProductService productService) {
        this.productService = productService;
    }

    // Display all products
    @GetMapping("/catalog")
    public String showProductCatalog(
            Model model,
            HttpServletRequest request) {

        List<Product> products = productService.getAllProducts();

        boolean canManageProducts = request.isUserInRole("ADMIN") ||
                request.isUserInRole("STAFF");

        model.addAttribute("products", products);
        model.addAttribute("pageTitle", "StockFlow Product Catalog");
        model.addAttribute("canManageProducts", canManageProducts);

        return "product-listing";
    }

    // Display selected product details
    @GetMapping("/catalog/{id}")
    public String showProductDetails(
            @PathVariable Long id,
            Model model,
            HttpServletRequest request) {

        Product product = productService.getProductById(id).orElse(null);

        if (product == null) {
            return "redirect:/catalog";
        }

        boolean canManageProducts = request.isUserInRole("ADMIN") ||
                request.isUserInRole("STAFF");

        model.addAttribute("product", product);
        model.addAttribute("pageTitle", "Product Details");
        model.addAttribute("canManageProducts", canManageProducts);

        return "product-details";
    }
}