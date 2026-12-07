package com.marcos.estik.user.application.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.marcos.estik.user.application.port.in.ResetUserPasswordPort;
import com.marcos.estik.user.application.port.out.UserRepositoryPort;
import com.marcos.estik.user.domain.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResetUserPasswordUseCase implements ResetUserPasswordPort {
    
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public void execute(UUID userId, String password) {
        User user = userRepositoryPort.findById(userId);
        user.changePassword(password);
        userRepositoryPort.save(user);
    }
}
