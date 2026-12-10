package com.marcos.estik.network.application.ports.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.marcos.estik.network.application.ports.in.DeleteInterfaceByIdPort;
import com.marcos.estik.network.application.ports.out.InterfaceRepositoryPort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DeleteInterfaceByIdUseCase implements DeleteInterfaceByIdPort {

    private final InterfaceRepositoryPort interfaceRepositoryPort;

    @Override
    public void execute(UUID id) {
        interfaceRepositoryPort.deleteById(id);
    }
}