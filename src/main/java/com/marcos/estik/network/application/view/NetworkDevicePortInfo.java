package com.marcos.estik.network.application.view;

import java.util.UUID;

public record NetworkDevicePortInfo(
    UUID id,
    Integer port,
    NetworkDeviceInfo networkDevice,
    NetworkInterfaceView networkInterface
) {

}
