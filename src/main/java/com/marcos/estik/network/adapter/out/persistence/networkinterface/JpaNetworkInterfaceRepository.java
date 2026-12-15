package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JpaNetworkInterfaceRepository 
    extends JpaRepository<NetworkInterfaceEntity, UUID>, JpaSpecificationExecutor<NetworkInterfaceEntity> {

    Page<NetworkInterfaceEntity> findByEquipamentContainingIgnoreCase(String equipament, Pageable pageable);

    Optional<NetworkInterfaceEntity> findByNetworkDevicePortId(UUID portId);

    Boolean existsByNetworkDevicePortIdOrLinkedDevicePortId(UUID portId, UUID linkedPortId);

}
