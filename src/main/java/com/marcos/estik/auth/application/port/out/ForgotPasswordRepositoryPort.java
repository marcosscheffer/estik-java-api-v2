package com.marcos.estik.auth.application.port.out;

import com.marcos.estik.auth.domain.ForgotPassword;

public interface ForgotPasswordRepositoryPort {
    
    ForgotPassword findByToken(String token);

    ForgotPassword save(ForgotPassword forgotPassword);

}
