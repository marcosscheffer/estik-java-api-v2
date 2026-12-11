package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record NetworkDeviceView(
    UUID id,
    String name,
    Integer quantityPorts,
    Instant createdAt,
    NetworkFacilityInfo facility,
    List<NetworkDevicePortInfo> ports
) {

}
