package com.flaemysport.portfolio.dto.auth;

import java.util.UUID;

public record AuthResponse(
        String token,
        String tokenType,
        UUID userId,
        String username,
        String role
) {
}
