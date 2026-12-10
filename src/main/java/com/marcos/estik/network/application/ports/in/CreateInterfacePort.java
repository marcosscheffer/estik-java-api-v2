package com.marcos.estik.network.application.ports.in;

import com.marcos.estik.network.application.command.CreateInterfaceCommand;
import com.marcos.estik.network.application.view.NetworkInterfaceView;

public interface CreateInterfacePort {
    
    NetworkInterfaceView execute(CreateInterfaceCommand command);

}
