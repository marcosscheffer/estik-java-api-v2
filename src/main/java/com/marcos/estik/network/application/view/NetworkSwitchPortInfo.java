package com.marcos.estik.network.application.view;

import java.util.UUID;

public record NetworkSwitchPortInfo(
    UUID id,
    Integer port,
    NetworkSwitchInfo networkSwitch,
    NetworkInterfaceView networkInterface
) {

}
