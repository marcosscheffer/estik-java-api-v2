package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

public final class NetworkInterfaceSpecification {

    public static Specification<NetworkInterfaceEntity> equipamentContain(String equipament) {
        return equipament == null || equipament.isBlank()
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.like(cb.lower(root.get("equipament")), "%" + equipament.toLowerCase() + "%");
    }

    public static Specification<NetworkInterfaceEntity> computerIs(UUID computerId) {
        return computerId == null 
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.equal(root.get("computerId"), computerId);
    }

    public static Specification<NetworkInterfaceEntity> ipContain(String ip) {
        return ip == null || ip.isBlank()
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.like(root.get("ip"), "%" + ip + "%");
    }

    public static Specification<NetworkInterfaceEntity> macContain(String mac) {
        return mac == null || mac.isBlank()
            ? Specification.unrestricted()
            : (root, q, cb) -> cb.like(cb.lower(root.get("mac")), "%" + mac.toLowerCase() + "%");
    }
}
