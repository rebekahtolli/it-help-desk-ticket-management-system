
package com.helpdesk.helpdesk_backend.controller;

import com.helpdesk.helpdesk_backend.model.User;
import com.helpdesk.helpdesk_backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public AuthResponse getCurrentUser(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User account not found"));

        return new AuthResponse(
                user.getUsername(),
                user.getRole(),
                user.getFullName()
        );
    }

    public record AuthResponse(
            String username,
            String role,
            String fullName
    ) {
    }
}