package com.brokerfos.auth.security;

import com.brokerfos.auth.entity.User;
import com.brokerfos.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityContextCurrentUserProvider implements CurrentUserProvider {

    private final UserRepository userRepository;

    @Override
    public User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new InsufficientAuthenticationException(
                    "Authentication is required"
            );
        }

        String email = authentication.getName();

        if (email == null || email.isBlank() || "anonymousUser".equals(email)) {
            throw new InsufficientAuthenticationException(
                    "Authenticated user could not be identified"
            );
        }

        return userRepository.findByEmail(email.toLowerCase())
                .orElseThrow(() -> new InsufficientAuthenticationException(
                        "Authenticated user no longer exists"
                ));
    }
}