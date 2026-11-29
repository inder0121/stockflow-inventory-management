
package com.stockflow.service;

import com.stockflow.model.Product;
import com.stockflow.model.User;
import com.stockflow.repository.ProductRepository;
import com.stockflow.repository.UserRepository;

import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Admin Dashboard and User Management
// Developed by Inderjeet Singh Gharu
// CPAN-228 - Project Deliverable 2

@Service
@PreAuthorize("hasRole('ADMIN')")
@Transactional(readOnly = true)
public class AdminService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    private static final Set<String> VALID_ROLES = Set.of("ADMIN", "STAFF", "VIEWER");

    public AdminService(
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // Get dashboard statistics
    public Map<String, Long> getDashboardStatistics() {

        List<User> users = userRepository.findAll();

        long totalAdmins = users.stream()
                .filter(user -> "ADMIN".equals(user.getRole()))
                .count();

        long totalStaff = users.stream()
                .filter(user -> "STAFF".equals(user.getRole()))
                .count();

        long totalViewers = users.stream()
                .filter(user -> "VIEWER".equals(user.getRole()))
                .count();

        long activeUsers = users.stream()
                .filter(User::isEnabled)
                .count();

        Map<String, Long> statistics = new LinkedHashMap<>();

        statistics.put("totalProducts", productRepository.count());
        statistics.put("totalUsers", (long) users.size());
        statistics.put("totalAdmins", totalAdmins);
        statistics.put("totalStaff", totalStaff);
        statistics.put("totalViewers", totalViewers);
        statistics.put("activeUsers", activeUsers);
        statistics.put("disabledUsers", users.size() - activeUsers);

        return statistics;
    }

    // Retrieve all products
    public List<Product> getAllProducts() {

        return productRepository.findAll(
                Sort.by(Sort.Direction.DESC, "id"));
    }

    // Retrieve all registered users safely
    public List<UserSummary> getAllUsers() {

        return userRepository.findAll(
                Sort.by(Sort.Direction.ASC, "username")).stream()
                .map(this::toUserSummary)
                .toList();
    }

    // Find a user by ID
    public UserSummary getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User account not found."));

        return toUserSummary(user);
    }

    // Update user role and account status
    @Transactional
    public void updateUserAccount(
            Long id,
            String role,
            boolean enabled) {

        // Validate the selected role
        if (role == null || !VALID_ROLES.contains(role)) {

            throw new IllegalArgumentException(
                    "Please select a valid user role.");
        }

        // Find the existing account
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User account not found."));

        // Identify the currently logged-in administrator
        String currentUsername = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // Prevent administrators from locking themselves out
        if (user.getUsername().equals(currentUsername)) {

            if (!"ADMIN".equals(role) || !enabled) {

                throw new IllegalArgumentException(
                        "You cannot disable or remove your own administrator access.");
            }
        }

        // Protect the last enabled administrator
        if ("ADMIN".equals(user.getRole())
                && user.isEnabled()
                && (!"ADMIN".equals(role) || !enabled)) {

            long enabledAdmins = userRepository.findAll()
                    .stream()
                    .filter(account -> "ADMIN".equals(account.getRole()))
                    .filter(User::isEnabled)
                    .count();

            if (enabledAdmins <= 1) {

                throw new IllegalArgumentException(
                        "At least one enabled administrator must remain.");
            }
        }

        // Update only authorized account fields
        user.setRole(role);
        user.setEnabled(enabled);

        userRepository.save(user);
    }

    // Convert entity to safe user information
    private UserSummary toUserSummary(User user) {

        return new UserSummary(
                user.getId(),
                user.getFullName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.isEnabled());
    }

    // User information without passwords
    public record UserSummary(
            Long id,
            String fullName,
            String username,
            String email,
            String role,
            boolean enabled) {
    }
}
