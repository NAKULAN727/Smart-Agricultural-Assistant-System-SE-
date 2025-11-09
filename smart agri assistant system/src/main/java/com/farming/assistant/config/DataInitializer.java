package com.farming.assistant.config;

import com.farming.assistant.entity.User;
import com.farming.assistant.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if no users exist
        if (userService.getAllUsers().isEmpty()) {
            userService.createUser("admin", "admin123", "admin@farm.com", User.Role.ADMIN);
            userService.createUser("operator", "operator123", "operator@farm.com", User.Role.OPERATOR);
            userService.createUser("viewer", "viewer123", "viewer@farm.com", User.Role.VIEWER);
            
            System.out.println("Default users created:");
            System.out.println("Admin: admin/admin123");
            System.out.println("Operator: operator/operator123");
            System.out.println("Viewer: viewer/viewer123");
        }
    }
}