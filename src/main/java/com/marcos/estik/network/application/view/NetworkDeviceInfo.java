package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.UUID;

public record NetworkDeviceInfo(
    UUID id,
    String name,
    Integer quantityPorts,
    Instant createdAt,
    NetworkFacilityInfo facility
) {
    
}
