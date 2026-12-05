package com.helpdesk.helpdesk_backend;

import com.helpdesk.helpdesk_backend.model.User;
import com.helpdesk.helpdesk_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            createOrUpdateUser(
                    userRepository,
                    passwordEncoder,
                    "rebekah.tolliver",
                    "StaffDemo123!",
                    "IT_STAFF",
                    "Rebekah Tolliver",
                    "rebekah.tolliver@example.com"
            );

            createOrUpdateUser(
                    userRepository,
                    passwordEncoder,
                    "griffin.hulet",
                    "StaffDemo123!",
                    "IT_STAFF",
                    "Griffin Hulet",
                    "griffin.hulet@example.com"
            );

            createOrUpdateUser(
                    userRepository,
                    passwordEncoder,
                    "alex.carter",
                    "RequesterDemo123!",
                    "REQUESTER",
                    "Alex Carter",
                    "alex.carter@example.com"
            );

            createOrUpdateUser(
                    userRepository,
                    passwordEncoder,
                    "kaleb.edwards",
                    "RequesterDemo123!",
                    "REQUESTER",
                    "Kaleb Edwards",
                    "kaleb.edwards@example.com"
            );
        };
    }

    private void createOrUpdateUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String username,
            String password,
            String role,
            String fullName,
            String email) {

        User user = userRepository.findByUsername(username)
                .orElseGet(() -> new User(
                        username,
                        passwordEncoder.encode(password),
                        role,
                        fullName,
                        email
                ));

        if (user.getId() != null
                && "NOT_USED_FOR_AUTHENTICATION".equals(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(password));
        }

        userRepository.save(user);
    }
}