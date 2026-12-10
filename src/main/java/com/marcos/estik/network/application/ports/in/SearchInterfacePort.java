package com.marcos.estik.network.application.ports.in;

import com.marcos.estik.network.application.command.SearchInterfaceCommand;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface SearchInterfacePort {
    
    PageResult<NetworkInterfaceView> execute(SearchInterfaceCommand command , PageQuery page);

}
