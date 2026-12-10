package com.marcos.estik.network.application.ports.out;

import java.util.UUID;

import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface NetworkSwitchRepositoryPort {
    
    NetworkSwitch findById(UUID id);

    PageResult<NetworkSwitch> search(String name, UUID facilityId, PageQuery page);

    NetworkSwitch save(NetworkSwitch networkSwitch);

    void deleteById(UUID id);

}
