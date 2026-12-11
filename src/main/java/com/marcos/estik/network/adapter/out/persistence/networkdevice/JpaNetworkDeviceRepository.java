package com.marcos.estik.network.adapter.out.persistence.networkdevice;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JpaNetworkDeviceRepository 
    extends JpaRepository<NetworkDeviceEntity, UUID>, JpaSpecificationExecutor<NetworkDeviceEntity> {

}
