package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkInterfaceSummaryResponse(
    UUID id,
    String equipament,
    String ip,
    String mac,
    String point,
    String ramal,
    Integer port,
    NetworkComputerResponse computer,
    NetworkSwitchSummaryResponse networkSwitch
) {
    
}
