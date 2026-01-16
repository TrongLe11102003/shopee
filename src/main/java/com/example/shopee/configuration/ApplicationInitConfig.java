package com.example.shopee.configuration;

import com.example.shopee.entity.Role;
import com.example.shopee.entity.User;
import com.example.shopee.enums.Gender;
import com.example.shopee.repository.RoleRepository; // Nhớ tạo Repository này
import com.example.shopee.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    @ConditionalOnProperty(
            prefix = "spring",
            value = "datasource.driverClassName",
            havingValue = "com.mysql.cj.jdbc.Driver")
    ApplicationRunner applicationRunner(UserRepository userRepository, RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.findById("ADMIN").isEmpty()) {
                roleRepository.save(Role.builder().name("ADMIN").description("Quản trị viên").build());
            }
            if (roleRepository.findById("USER").isEmpty()) {
                roleRepository.save(Role.builder().name("USER").description("Người dùng").build());
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                Role adminRole = roleRepository.findById("ADMIN").orElseThrow();

                Set<Role> roles = new HashSet<>();
                roles.add(adminRole);

                User user = User.builder()
                        .username("admin")
                        .passwordHash(passwordEncoder.encode("admin"))
                        .email("admin@example.com")
                        .firstName("System")
                        .lastName("Admin")
                        .dob(LocalDate.of(2000, 1, 1))
                        .gender(Gender.MALE)
                        .isActive(true)
                        .roles(roles)
                        .build();

                userRepository.save(user);
                log.warn("ADMIN user has been created with default password: 'admin'. Please change it immediately!");
            }
        };
    }
}