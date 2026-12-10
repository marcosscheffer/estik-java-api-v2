package com.marcos.estik.network.application.ports.out;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkComputerInfo;

public interface LoadNetworkFindComputerByIdPort {
    
    NetworkComputerInfo execute(UUID computerId);

}
