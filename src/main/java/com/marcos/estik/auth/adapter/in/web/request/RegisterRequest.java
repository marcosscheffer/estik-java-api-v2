package com.marcos.estik.auth.adapter.in.web.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
    @Email
    @NotBlank
    String email,
    @NotBlank 
    String username,
    @NotBlank
    String password
) {
    
}
