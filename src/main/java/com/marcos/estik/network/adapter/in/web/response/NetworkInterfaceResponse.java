package com.marcos.estik.network.adapter.in.web.response;

import java.time.Instant;
import java.util.UUID;

public record NetworkInterfaceResponse(
    UUID id,
    NetworkComputerResponse computer,
    String equipament,
    String ramal,
    String mac,
    String point,
    String ip,
    NetworkSwitchPortSummaryResponse networkSwitchPort,
    Instant createdAt
) {

}
