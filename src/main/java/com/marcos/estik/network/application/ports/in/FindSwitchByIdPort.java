package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkSwitchView;

public interface FindSwitchByIdPort {

    NetworkSwitchView execute(UUID id);
    
}