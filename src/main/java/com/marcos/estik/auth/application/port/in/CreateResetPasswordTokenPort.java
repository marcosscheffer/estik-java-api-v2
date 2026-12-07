package com.marcos.estik.auth.application.port.in;

public interface CreateResetPasswordTokenPort {
    
    void execute(String email);

}
