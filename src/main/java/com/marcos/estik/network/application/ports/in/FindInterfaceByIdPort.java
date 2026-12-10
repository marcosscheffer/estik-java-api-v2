package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkInterfaceView;

public interface FindInterfaceByIdPort {

    NetworkInterfaceView execute(UUID id);
    
}