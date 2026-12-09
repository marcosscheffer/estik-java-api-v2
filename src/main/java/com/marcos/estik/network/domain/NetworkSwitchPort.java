package com.marcos.estik.network.domain;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkSwitchPort {
    private UUID id;
    private UUID networkSwitchId;
    private Integer port;

    public static NetworkSwitchPort create(
        UUID networkSwitchId,
        Integer port
    ) {
        return new NetworkSwitchPort(
            UUID.randomUUID(), 
            networkSwitchId, 
            port
        );
    }
}
