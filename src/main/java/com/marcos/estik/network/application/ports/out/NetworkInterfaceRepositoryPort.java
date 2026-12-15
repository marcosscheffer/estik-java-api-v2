package com.marcos.estik.network.application.ports.out;

import java.util.UUID;

import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

public interface NetworkInterfaceRepositoryPort {
    
    NetworkInterface findById(UUID id);

    PageResult<NetworkInterface> search(String equipament, UUID computerId, String ip, String mac, PageQuery page);

    NetworkInterface save(NetworkInterface networkInterface);

    NetworkInterface findByPortId(UUID portId);

    void deleteById(UUID id);

    Boolean existsByNetworkDevicePortIdOrLinkedDevicePortId(UUID id);

}
