package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNetworkInterfaceRepository extends JpaRepository<NetworkInterfaceEntity, UUID> {

    Page<NetworkInterfaceEntity> findByEquipamentContainingIgnoreCase(String equipament, Pageable pageable);

    Optional<NetworkInterfaceEntity> findByNetworkSwitchPortId(UUID portId);
    
}
