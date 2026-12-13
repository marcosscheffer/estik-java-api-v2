package com.marcos.estik.network.adapter.out.persistence.networkdeviceport;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.network.application.ports.out.NetworkDevicePortRepositoryPort;
import com.marcos.estik.network.domain.NetworkDevicePort;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NetworkDevicePortRepositoryAdapter implements NetworkDevicePortRepositoryPort {
    
    private final JpaNetworkDevicePortRepository jpaNetworkDevicePortRepository;
    private final NetworkDevicePortPersistenceMapper networkDevicePortPersistenceMapper;

    @Override
    public NetworkDevicePort findById(UUID id) {
        return networkDevicePortPersistenceMapper.toDomain(
            jpaNetworkDevicePortRepository.findById(id).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public Collection<NetworkDevicePort> saveAll(Collection<NetworkDevicePort> networkDevicePort) {
        Collection<NetworkDevicePortEntity> ports = networkDevicePort.stream().map(networkDevicePortPersistenceMapper::toEntity).toList(); 
        Collection<NetworkDevicePortEntity> portsSaved = jpaNetworkDevicePortRepository.saveAll(ports);
        return portsSaved.stream().map(networkDevicePortPersistenceMapper::toDomain).toList();
    }

    @Override
    public List<NetworkDevicePort> findByDeviceId(UUID deviceId) {
        List<NetworkDevicePortEntity> ports = jpaNetworkDevicePortRepository.findByNetworkDeviceId(deviceId);
        return ports.stream().map(networkDevicePortPersistenceMapper::toDomain).toList();
    }
}
