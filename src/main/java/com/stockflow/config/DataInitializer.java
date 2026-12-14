package com.stockflow.config;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.stockflow.model.User;
import com.stockflow.model.Product;
import com.stockflow.repository.UserRepository;
import com.stockflow.repository.ProductRepository;

@Configuration
public class DataInitializer {

    // Database Account Initialization - Harpreet Kaur

    @Bean
    public CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,

            @Value("${STOCKFLOW_ADMIN_PASSWORD:}")
            String adminPassword,

            @Value("${STOCKFLOW_STAFF_PASSWORD:}")
            String staffPassword,

            @Value("${STOCKFLOW_VIEWER_PASSWORD:}")
            String viewerPassword) {

        return args -> {

            createUser(
                    userRepository,
                    passwordEncoder,
                    "StockFlow Administrator",
                    "admin",
                    "admin@stockflow.example",
                    adminPassword,
                    "ADMIN"
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "StockFlow Staff",
                    "staff",
                    "staff@stockflow.example",
                    staffPassword,
                    "STAFF"
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "StockFlow Viewer",
                    "viewer",
                    "viewer@stockflow.example",
                    viewerPassword,
                    "VIEWER"
            );
        };
    }

    private void createUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String fullName,
            String username,
            String email,
            String password,
            String role) {

        if (password == null || password.isBlank()) {
            return;
        }

        if (userRepository.existsByUsername(username)
                || userRepository.existsByEmail(email)) {
            return;
        }

        User user = new User();

        user.setFullName(fullName);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setEnabled(true);

        userRepository.save(user);

        System.out.println(
                "StockFlow account initialized: "
                + username + " | Role: " + role
        );
    }

    // Deliverable 3 - Sample Product Initialization

    @Bean
    public CommandLineRunner initializeProducts(
            ProductRepository productRepository,
            @Value("${stockflow.seed-products:false}")
            boolean seedProducts) {

        return args -> {

            // Only initialize demonstration data when enabled
            if (!seedProducts) {
                return;
            }

            // Preserve existing products and prevent duplicates
            if (productRepository.count() > 0) {
                System.out.println(
                        "StockFlow products already exist. "
                        + "Skipping sample product initialization."
                );
                return;
            }

            List<Product> products = List.of(

                createProduct(
                    "Laptop",
                    "LAP-001",
                    "High-performance laptop suitable for work, "
                    + "education and everyday computing.",
                    "999.99",
                    1L,
                    1L
                ),

                createProduct(
                    "Wireless Mouse",
                    "MOU-002",
                    "Ergonomic wireless mouse with smooth tracking "
                    + "and reliable connectivity.",
                    "29.99",
                    2L,
                    2L
                ),

                createProduct(
                    "Keyboard",
                    "KEY-003",
                    "Comfortable keyboard designed for everyday "
                    + "typing and productivity.",
                    "49.99",
                    2L,
                    2L
                ),

                createProduct(
                    "Monitor",
                    "MON-004",
                    "High-definition monitor suitable for office "
                    + "work, entertainment and multitasking.",
                    "249.99",
                    3L,
                    3L
                ),

                createProduct(
                    "USB Cable",
                    "USB-005",
                    "Durable USB cable for charging "
                    + "and data transfer.",
                    "9.99",
                    4L,
                    4L
                )
            );

            productRepository.saveAll(products);

            System.out.println(
                    "StockFlow initialized 5 sample products."
            );

            productRepository.findAll().forEach(product ->
                    System.out.println(
                            "Product ID: " + product.getId()
                            + " | Name: " + product.getName()
                            + " | SKU: " + product.getSku()
                    )
            );
        };
    }

    private Product createProduct(
            String name,
            String sku,
            String description,
            String price,
            Long brandId,
            Long categoryId) {

        Product product = new Product();

        product.setName(name);
        product.setSku(sku);
        product.setDescription(description);
        product.setUnitPrice(new BigDecimal(price));
        product.setBrandId(brandId);
        product.setCategoryId(categoryId);

        return product;
    }
}