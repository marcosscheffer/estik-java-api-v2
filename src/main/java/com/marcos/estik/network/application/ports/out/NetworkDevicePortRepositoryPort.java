package com.marcos.estik.network.application.ports.out;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import com.marcos.estik.network.domain.NetworkDevicePort;

public interface NetworkDevicePortRepositoryPort {
    
    NetworkDevicePort findById(UUID id);

    List<NetworkDevicePort> findByDeviceId(UUID deviceId);

    Collection<NetworkDevicePort> saveAll(Collection<NetworkDevicePort> networkDevicePorts);

}
