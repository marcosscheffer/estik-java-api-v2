package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.marcos.estik.network.application.ports.in.DeleteDeviceByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.domain.exception.DeviceInUseException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class DeleteDeviceByIdUseCase implements DeleteDeviceByIdPort {
    
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    
    @Override
    public void execute(UUID id) {
        try {
            networkDeviceRepositoryPort.deleteById(id);
        } catch (DataIntegrityViolationException exception) {
            throw new DeviceInUseException(exception.getMessage());
        }
    }
}
