package com.marcos.estik.network.application.ports.in;

import com.marcos.estik.network.application.command.CreateSwitchCommand;
import com.marcos.estik.network.application.view.NetworkSwitchView;

public interface CreateSwitchPort {
    
    NetworkSwitchView execute(CreateSwitchCommand command);

}
