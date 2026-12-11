package com.marcos.estik.network.domain;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkDevicePort {
    private UUID id;
    private UUID networkDeviceId;
    private Integer port;

    public static NetworkDevicePort create(
        UUID networkDeviceId,
        Integer port
    ) {
        return new NetworkDevicePort(
            UUID.randomUUID(), 
            networkDeviceId, 
            port
        );
    }
}
