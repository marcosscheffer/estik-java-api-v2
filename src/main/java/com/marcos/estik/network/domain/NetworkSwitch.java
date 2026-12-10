package com.marcos.estik.network.domain;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.network.domain.exception.QuantityPortsSwitchInvalidException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkSwitch {
    private UUID id;
    private String name;
    private Integer quantityPorts;
    private UUID facilityId;
    private Instant createdAt;

    public static NetworkSwitch create(
        String name,
        Integer quantityPorts,
        UUID facilityId
    ) {
        if (quantityPorts == null || quantityPorts <= 0 ) {
            throw new QuantityPortsSwitchInvalidException("Quantity ports for switch is invalid");
        }

        return new NetworkSwitch(
            UUID.randomUUID(),
            name,
            quantityPorts,
            facilityId,
            Instant.now()
        );
    }
}
