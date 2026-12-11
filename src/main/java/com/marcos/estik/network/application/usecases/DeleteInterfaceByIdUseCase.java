package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.marcos.estik.network.application.ports.in.DeleteInterfaceByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DeleteInterfaceByIdUseCase implements DeleteInterfaceByIdPort {

    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;

    @Override
    public void execute(UUID id) {
        networkInterfaceRepositoryPort.deleteById(id);
    }
}