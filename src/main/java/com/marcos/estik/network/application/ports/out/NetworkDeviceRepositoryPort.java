package com.marcos.estik.network.application.ports.out;

import java.util.UUID;

import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface NetworkDeviceRepositoryPort {
    
    NetworkDevice findById(UUID id);

    PageResult<NetworkDevice> search(String name, UUID facilityId, PageQuery page);

    NetworkDevice save(NetworkDevice networkSwitch);

    void deleteById(UUID id);

}
