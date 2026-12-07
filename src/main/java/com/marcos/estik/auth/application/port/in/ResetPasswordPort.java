package com.marcos.estik.auth.application.port.in;

public interface ResetPasswordPort {
    
    void execute(String token, String newPassword);

}
