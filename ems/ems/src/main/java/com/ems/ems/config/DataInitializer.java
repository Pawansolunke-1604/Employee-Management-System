package com.ems.ems.config;

import com.ems.ems.entity.User;
import com.ems.ems.enums.Role;
import com.ems.ems.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepository,
                                PasswordEncoder passwordEncoder) {
        return args -> {

            if (userRepository.findByEmail("admin@ems.com").isEmpty()) {

                User admin = new User();
                admin.setEmail("admin@ems.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);
                admin.setActive(true);

                userRepository.save(admin);

                System.out.println("✅ Default Admin Created");
            }
        };
    }
}

