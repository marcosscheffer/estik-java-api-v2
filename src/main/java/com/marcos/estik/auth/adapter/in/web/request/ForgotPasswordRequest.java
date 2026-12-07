package com.marcos.estik.auth.adapter.in.web.request;

import jakarta.validation.constraints.Email;

public record ForgotPasswordRequest(
    @Email
    String email
) {
    
}
