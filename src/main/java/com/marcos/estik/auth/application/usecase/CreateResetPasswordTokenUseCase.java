package com.marcos.estik.auth.application.usecase;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.marcos.estik.auth.application.port.in.CreateResetPasswordTokenPort;
import com.marcos.estik.auth.application.port.out.ForgotPasswordRepositoryPort;
import com.marcos.estik.auth.application.port.out.LoadAuthFindUserByEmailPort;
import com.marcos.estik.auth.application.port.out.SecureResetTokenPort;
import com.marcos.estik.auth.domain.ForgotPassword;
import com.marcos.estik.shared.adapter.in.MailSenderPort;
import com.marcos.estik.shared.adapter.in.web.HashText;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreateResetPasswordTokenUseCase implements CreateResetPasswordTokenPort {
    
    private final LoadAuthFindUserByEmailPort loadAuthFindUserByEmailPort;
    private final ForgotPasswordRepositoryPort forgotPasswordRepositoryPort;
    private final SecureResetTokenPort secureResetTokenPort;
    private final MailSenderPort mailSender;
    
    @Value("${app.frontend-url}")
    private String frontendUrl;

    @Override
    public void execute(String email) {
        String secureResetToken = secureResetTokenPort.generateSecureToken();
        ForgotPassword forgotPassword = ForgotPassword.create(
            loadAuthFindUserByEmailPort.execute(email),
            HashText.hash(secureResetToken)
        );

        forgotPasswordRepositoryPort.save(forgotPassword);

        String link = frontendUrl + "/reset-password?token=" + secureResetToken;

        mailSender.send(
            email,
            "estik - password recovery" ,
            "We received a request to reset your password on Estik." + 
            "Click the link below to create a new password:\n\n" +
            link + "\n\n" +
            "The link is valid for 30 minutes and can only be used once.\n\n" +
            "If you did not request this, ignore this email. Your password remains the same."
        );
    }
}