package com.milktea.userrole.config;

import com.milktea.userrole.entity.User;
import com.milktea.userrole.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner seedUsers() {
        return args -> {
            createUserIfMissing("admin@milktea.com", "0900000001", "ROLE_ADMIN");
            createUserIfMissing("staff@milktea.com", "0900000002", "ROLE_STAFF");
            createUserIfMissing("customer@milktea.com", "0900000003", "ROLE_USER");
        };
    }

    private void createUserIfMissing(String email, String phone, String role) {
        if (userRepository.existsByEmail(email)) {
            return;
        }

        User user = User.builder()
                .email(email)
                .phone(phone)
                .password(passwordEncoder.encode("123456"))
                .role(role)
                .build();
        userRepository.save(user);
    }
}
