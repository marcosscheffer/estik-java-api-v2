package com.marcos.estik.network.adapter.out.persistence.networkdevice;

import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

public final class NetworkDeviceSpecification {

    public static Specification<NetworkDeviceEntity> facilityIs(UUID facilityId) {
        return facilityId == null
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.equal(root.get("facilityId"), facilityId);
    } 

    public static Specification<NetworkDeviceEntity> nameContain(String name) {
        return name == null || name.isBlank()
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }
    
}
