package com.marcos.estik.auth.adapter.in.web.request;

public record ResetPasswordRequest(
    String newPassword,
    String token
) {
    
}
