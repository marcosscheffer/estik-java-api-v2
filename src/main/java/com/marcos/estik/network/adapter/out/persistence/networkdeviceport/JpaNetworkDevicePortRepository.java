package com.marcos.estik.network.adapter.out.persistence.networkdeviceport;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNetworkDevicePortRepository extends JpaRepository<NetworkDevicePortEntity, UUID> {

    List<NetworkDevicePortEntity> findByNetworkDeviceId(UUID deviceId);
    
}
