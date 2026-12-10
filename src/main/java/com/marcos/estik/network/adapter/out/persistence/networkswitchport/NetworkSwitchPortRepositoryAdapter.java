package com.marcos.estik.network.adapter.out.persistence.networkswitchport;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.network.application.ports.out.NetworkSwitchPortRepositoryPort;
import com.marcos.estik.network.domain.NetworkSwitchPort;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NetworkSwitchPortRepositoryAdapter implements NetworkSwitchPortRepositoryPort {
    
    private final JpaNetworkSwitchPortRepository jpaNetworkSwitchPortRepository;
    private final NetworkSwitchPortPersistenceMapper networkSwitchPortPersistenceMapper;

    @Override
    public NetworkSwitchPort findById(UUID id) {
        return networkSwitchPortPersistenceMapper.toDomain(
            jpaNetworkSwitchPortRepository.findById(id).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public NetworkSwitchPort save(NetworkSwitchPort networkSwitchPort) {
        NetworkSwitchPortEntity networkSwitchPortEntity = networkSwitchPortPersistenceMapper.toEntity(networkSwitchPort);
        NetworkSwitchPortEntity networkSwitchPortEntitySaved = jpaNetworkSwitchPortRepository.save(networkSwitchPortEntity);
        return networkSwitchPortPersistenceMapper.toDomain(networkSwitchPortEntitySaved);
    }

    @Override
    public List<NetworkSwitchPort> findBySwitchId(UUID switchId) {
        List<NetworkSwitchPortEntity> ports = jpaNetworkSwitchPortRepository.findByNetworkSwitchId(switchId);
        return ports.stream().map(networkSwitchPortPersistenceMapper::toDomain).toList();
    }
}
