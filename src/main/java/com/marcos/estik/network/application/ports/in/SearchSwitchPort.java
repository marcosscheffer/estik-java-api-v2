package com.marcos.estik.network.application.ports.in;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface SearchSwitchPort {
    
    PageResult<NetworkSwitchView> execute(String name, UUID facilityId, PageQuery page);

}
