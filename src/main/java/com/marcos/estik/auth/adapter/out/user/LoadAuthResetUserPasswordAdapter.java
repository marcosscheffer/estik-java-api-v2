package com.marcos.estik.auth.adapter.out.user;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.auth.application.port.out.LoadAuthResetUserPasswordPort;
import com.marcos.estik.user.application.port.in.ResetUserPasswordPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoadAuthResetUserPasswordAdapter implements LoadAuthResetUserPasswordPort {
    
    private final ResetUserPasswordPort resetUserPasswordPort;
    
    @Override
    public void execute(UUID userId, String newPassword) {
        resetUserPasswordPort.execute(userId, newPassword);
    }
    
}
