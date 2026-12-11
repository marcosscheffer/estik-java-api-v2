package com.marcos.estik.network.application.ports.in;

import com.marcos.estik.network.application.command.CreateDeviceCommand;
import com.marcos.estik.network.application.view.NetworkDeviceView;

public interface CreateDevicePort {
    
    NetworkDeviceView execute(CreateDeviceCommand command);

}
