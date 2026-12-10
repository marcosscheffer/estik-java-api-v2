package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

public interface DeleteSwitchByIdPort {
    
    void execute(UUID id);

}
