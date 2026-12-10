package com.marcos.estik.network.application.command;

import com.marcos.estik.network.domain.NetworkConnectionEnum;

public record SearchInterfaceCommand(
    String equipament, 
    NetworkConnectionEnum connection
) {
    
}
