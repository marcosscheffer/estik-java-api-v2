package com.marcos.estik.network.application.ports.out;

import java.util.List;
import java.util.UUID;

import com.marcos.estik.network.domain.NetworkDevicePort;

public interface NetworkDevicePortRepositoryPort {
    
    NetworkDevicePort findById(UUID id);

    NetworkDevicePort save(NetworkDevicePort networkDevicePort);

    List<NetworkDevicePort> findByDeviceId(UUID deviceId);

}
