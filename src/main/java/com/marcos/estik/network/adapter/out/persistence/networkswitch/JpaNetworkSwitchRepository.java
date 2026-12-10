package com.marcos.estik.network.adapter.out.persistence.networkswitch;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JpaNetworkSwitchRepository 
    extends JpaRepository<NetworkSwitchEntity, UUID>, JpaSpecificationExecutor<NetworkSwitchEntity> {

}
