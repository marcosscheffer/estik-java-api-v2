package com.marcos.estik.auth.adapter.out.securerandom;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Component;

import com.marcos.estik.auth.application.port.out.SecureResetTokenPort;

@Component
public class SecureResetTokenAdapter implements SecureResetTokenPort {

    @Override
    public String generateSecureToken() {
        byte[] randomBytes = new byte[32];
        new SecureRandom().nextBytes(randomBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }
}