package com.marcos.estik.network.adapter.out.persistence.networkswitch;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NetworkSwitchRepositoryAdapter implements NetworkSwitchRepositoryPort {

    private final JpaNetworkSwitchRepository jpaNetworkSwitchRepository;
    private final NetworkSwitchPersistenceMapper networkSwitchPersistenceMapper;
    
    @Override
    public NetworkSwitch findById(UUID id) {
        return networkSwitchPersistenceMapper.toDomain(
            jpaNetworkSwitchRepository.findById(id).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public PageResult<NetworkSwitch> search(String name, UUID facilityId, PageQuery page) {
        Specification<NetworkSwitchEntity> spec = Specification.allOf(
            NetworkSwitchSpecification.facilityIs(facilityId),
            NetworkSwitchSpecification.nameContain(name)
        );

        Page<NetworkSwitchEntity> networkSwitchs = jpaNetworkSwitchRepository.findAll(spec, PageRequest.of(page.page(), page.size()));

        return new PageResult<NetworkSwitch>(
            networkSwitchs.stream().map(networkSwitchPersistenceMapper::toDomain).toList(),
            networkSwitchs.getNumber(),
            networkSwitchs.getSize(),
            networkSwitchs.getTotalElements(),
            networkSwitchs.getTotalPages()
        );
    }

    @Override
    public NetworkSwitch save(NetworkSwitch networkSwitch) {
        NetworkSwitchEntity networkSwitchEntity = networkSwitchPersistenceMapper.toEntity(networkSwitch);
        NetworkSwitchEntity networkSwitchEntitySaved = jpaNetworkSwitchRepository.save(networkSwitchEntity);
        return networkSwitchPersistenceMapper.toDomain(networkSwitchEntitySaved);
    }

    @Override
    public void deleteById(UUID id) {
        jpaNetworkSwitchRepository.deleteById(id);
    }
}
