package com.demo.security.config;

import com.demo.security.entity.Product;
import com.demo.security.entity.User;
import com.demo.security.repository.ProductRepository;
import com.demo.security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               ProductRepository productRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            // Pre-create two demo users
            userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "admin@demo.com"));
            userRepository.save(new User("testuser", passwordEncoder.encode("test123"), "test@demo.com"));

            // Pre-populate products
            productRepository.save(new Product("Laptop", "High-performance laptop", 999.99, 5));
            productRepository.save(new Product("Mouse", "Wireless mouse", 29.99, 50));
            productRepository.save(new Product("Keyboard", "Mechanical keyboard", 79.99, 25));
        };
    }
}
