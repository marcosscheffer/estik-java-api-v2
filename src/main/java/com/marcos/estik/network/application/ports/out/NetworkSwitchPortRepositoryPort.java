package com.marcos.estik.network.application.ports.out;

import java.util.List;
import java.util.UUID;

import com.marcos.estik.network.domain.NetworkSwitchPort;

public interface NetworkSwitchPortRepositoryPort {
    
    NetworkSwitchPort findById(UUID id);

    NetworkSwitchPort save(NetworkSwitchPort networkSwitchPort);

    List<NetworkSwitchPort> findBySwitchId(UUID switchId);

}
