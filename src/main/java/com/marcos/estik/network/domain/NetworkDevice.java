package com.marcos.estik.network.domain;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.network.domain.exception.QuantityPortsDeviceInvalidException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkDevice {
    private UUID id;
    private String name;
    private Integer quantityPorts;
    private String ip;
    private String mac;
    private UUID facilityId;
    private Instant createdAt;

    public static NetworkDevice create(
        String name,
        Integer quantityPorts,
        String ip,
        String mac,
        UUID facilityId
    ) {
        if (quantityPorts == null || quantityPorts <= 0 ) {
            throw new QuantityPortsDeviceInvalidException("Quantity ports for device is invalid");
        }

        return new NetworkDevice(
            UUID.randomUUID(),
            name,
            quantityPorts,
            ip,
            mac,
            facilityId,
            Instant.now()
        );
    }
}
