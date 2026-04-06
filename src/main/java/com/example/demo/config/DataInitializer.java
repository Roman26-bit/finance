package com.example.demo.config;

import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;
import com.example.demo.security.Role;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@AllArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initAdmin(UserRepo userRepo) {
        return args -> {

            String adminUserId = "admin";

            if (userRepo.findByUserId(adminUserId).isEmpty()) {

                User admin = new User();
                admin.setUsername("Admin");
                admin.setUserId("admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                admin.setStatus(Status.ACTIVE);

                userRepo.save(admin);

                System.out.println(" Admin created");
            } else {
                System.out.println("Admin already exists");
            }
        };
    }
}