package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

public interface DeleteDeviceByIdPort {
    
    void execute(UUID id);

}
