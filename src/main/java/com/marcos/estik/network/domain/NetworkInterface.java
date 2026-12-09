package com.marcos.estik.network.domain;

import java.time.Instant;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkInterface {
    private UUID id;
    private UUID computerId;
    private UUID networkSwitchPortId;
    private String equipament;
    private NetworkConnectionEnum connection;
    private String ramal;
    private String mac;
    private String point;
    private String ip;
    private Instant createdAt;
    private Instant updatedAt;

    public static NetworkInterface create(
        UUID computerId,
        UUID networkSwitchPortId,
        String equipament,
        NetworkConnectionEnum connection,
        String ramal,
        String mac,
        String point,
        String ip
    ) {
        return new NetworkInterface(
            UUID.randomUUID(),
            computerId,
            networkSwitchPortId,
            equipament,
            connection,
            ramal,
            mac,
            point,
            ip,
            Instant.now(),
            Instant.now()
        );
    }
}
