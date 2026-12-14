package com.marcos.estik.network.adapter.in.web.response;

import java.time.Instant;
import java.util.UUID;

public record NetworkInterfaceResponse(
    UUID id,
    NetworkComputerResponse computer,
    NetworkDeviceSummaryResponse linkedDevice,
    NetworkDevicePortSummaryResponse linkedDevicePort,
    String equipament,
    String ramal,
    String mac,
    String point,
    String ip,
    NetworkDevicePortSummaryResponse networkDevicePort,
    Instant createdAt
) {

}
