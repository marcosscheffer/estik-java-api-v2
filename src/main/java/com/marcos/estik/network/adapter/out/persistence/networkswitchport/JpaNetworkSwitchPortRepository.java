package com.marcos.estik.network.adapter.out.persistence.networkswitchport;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNetworkSwitchPortRepository extends JpaRepository<NetworkSwitchPortEntity, UUID> {

    List<NetworkSwitchPortEntity> findByNetworkSwitchId(UUID switchId);
    
}
