package com.marcos.estik.network.domain;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.network.domain.exception.EquipamentInvalidException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NetworkInterface {
    private UUID id;
    private UUID computerId;
    private UUID linkedDeviceId;
    private UUID linkedDevicePortId;
    private UUID networkDevicePortId;
    private String equipament;
    private String ramal;
    private String mac;
    private String point;
    private String ip;
    private Instant createdAt;

    public static NetworkInterface create(
        UUID computerId,
        UUID linkedDeviceId,
        UUID linkedDevicePortId,
        UUID networkDevicePortId,
        String equipament,
        String ramal,
        String mac,
        String point,
        String ip
    ) {
        if (computerId == null && (equipament == null || equipament.isBlank())) {
            throw new EquipamentInvalidException("Equipament is required");
        }
        
        return new NetworkInterface(
            UUID.randomUUID(),
            computerId,
            linkedDeviceId,
            linkedDevicePortId,
            networkDevicePortId,
            equipament,
            ramal,
            mac,
            point,
            ip,
            Instant.now()
        );
    }
}
