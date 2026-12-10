package com.marcos.estik.network.application.ports.in;

import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface SearchSwitchPort {
    
    PageResult<NetworkSwitchView> execute(String name, PageQuery page);

}
