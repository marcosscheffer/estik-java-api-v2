package com.marcos.estik.network.domain;

import java.time.Instant;
import java.util.UUID;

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
    private Instant updatedAt;

    public static NetworkSwitch create(
        String name,
        Integer quantityPorts,
        UUID facilityId
    ) {
        return new NetworkSwitch(
            UUID.randomUUID(),
            name,
            quantityPorts,
            facilityId,
            Instant.now(),
            Instant.now()
        );
    }
}
