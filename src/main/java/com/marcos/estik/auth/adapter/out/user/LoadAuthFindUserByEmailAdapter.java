package com.marcos.estik.auth.adapter.out.user;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.auth.application.port.out.LoadAuthFindUserByEmailPort;
import com.marcos.estik.user.application.port.in.FindUserByEmailPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoadAuthFindUserByEmailAdapter implements LoadAuthFindUserByEmailPort {

    private final FindUserByEmailPort findUserByEmailPort;
    
    @Override
    public UUID execute(String email) {
        return findUserByEmailPort.execute(email).user().getId();
    }
    
}
