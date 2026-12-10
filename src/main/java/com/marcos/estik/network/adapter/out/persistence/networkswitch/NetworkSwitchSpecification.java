package com.marcos.estik.network.adapter.out.persistence.networkswitch;

import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

public final class NetworkSwitchSpecification {

    public static Specification<NetworkSwitchEntity> facilityIs(UUID facilityId) {
        return facilityId == null
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.equal(root.get("facilityId"), facilityId);
    } 

    public static Specification<NetworkSwitchEntity> nameContain(String name) {
        return name == null || name.isBlank()
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }
    
}
