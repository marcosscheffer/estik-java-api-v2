package com.marcos.estik.auth.application.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.auth.adapter.out.persistence.ForgotPasswordRepository;
import com.marcos.estik.auth.application.port.in.ResetPasswordPort;
import com.marcos.estik.auth.application.port.out.LoadAuthResetUserPasswordPort;
import com.marcos.estik.auth.application.port.out.PasswordEncodePort;
import com.marcos.estik.auth.domain.ForgotPassword;
import com.marcos.estik.auth.domain.exception.ResetPasswordTokenInvalidException;
import com.marcos.estik.shared.adapter.in.web.HashText;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResetPasswordUseCase implements ResetPasswordPort {

    private final PasswordEncodePort passwordEncoder;
    private final ForgotPasswordRepository forgotPasswordRepository;
    private final LoadAuthResetUserPasswordPort loadAuthResetUserPasswordPort;

    @Override
    @Transactional
    public void execute(String token, String newPassword) {
        ForgotPassword forgotPassword = forgotPasswordRepository.findByToken(
            HashText.hash(token)
        );
        if (forgotPassword.getExpiresAt().isBefore(forgotPassword.getCreatedAt())) {
            throw new ResetPasswordTokenInvalidException("token invalid");
        }

        String password = passwordEncoder.encode(newPassword);
        loadAuthResetUserPasswordPort.execute(forgotPassword.getUserId(), password);
    }
}
