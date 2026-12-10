package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.marcos.estik.network.application.ports.in.DeleteSwitchByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.domain.exception.SwitchInUseException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DeleteSwitchByIdUseCase implements DeleteSwitchByIdPort {
    
    private final NetworkSwitchRepositoryPort switchRepositoryPort;
    
    @Override
    public void execute(UUID id) {
        try {
            switchRepositoryPort.deleteById(id);
        } catch (DataIntegrityViolationException exception) {
            throw new SwitchInUseException(exception.getMessage());
        }
    }
}
