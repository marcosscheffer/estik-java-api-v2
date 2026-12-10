package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record NetworkSwitchView(
    UUID id,
    String name,
    Integer quantityPorts,
    Instant createdAt,
    NetworkFacilityInfo facility,
    List<NetworkSwitchPortInfo> ports
) {

}
