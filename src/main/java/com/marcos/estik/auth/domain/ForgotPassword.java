package com.marcos.estik.auth.domain;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.auth.domain.exception.ResetPasswordTokenInvalidException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ForgotPassword {
    private UUID id;
    private UUID userId;
    private String token;
    private Instant createdAt;
    private Instant expiresAt;

    public static ForgotPassword create(UUID userId, String token) {
        return new ForgotPassword(
            UUID.randomUUID(),
            userId,
            token,
            Instant.now(),
            Instant.now().plusSeconds(300)
        );
    }

    public void verifyExpires() {
        if (Instant.now().isAfter(this.expiresAt)) {
            throw new ResetPasswordTokenInvalidException("token invalid");
        }
    }
}
