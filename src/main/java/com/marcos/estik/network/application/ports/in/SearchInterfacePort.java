package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface SearchInterfacePort {
    
    PageResult<NetworkInterfaceView> execute(
        String equipament, 
        UUID computerId, 
        String ip, 
        String mac, 
        PageQuery page
    );

}
