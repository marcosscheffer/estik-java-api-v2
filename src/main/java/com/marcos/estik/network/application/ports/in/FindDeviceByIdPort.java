package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkDeviceView;

public interface FindDeviceByIdPort {

    NetworkDeviceView execute(UUID id);
    
}