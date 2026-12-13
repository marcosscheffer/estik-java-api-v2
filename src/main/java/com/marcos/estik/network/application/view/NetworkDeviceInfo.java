package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.UUID;

public record NetworkDeviceInfo(
    UUID id,
    String name,
    Integer quantityPorts,
    String ip,
    String mac,
    Instant createdAt,
    NetworkFacilityInfo facility
) {
    
}
