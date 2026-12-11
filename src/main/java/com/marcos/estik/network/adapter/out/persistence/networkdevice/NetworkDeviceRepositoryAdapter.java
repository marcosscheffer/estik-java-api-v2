package com.marcos.estik.network.adapter.out.persistence.networkdevice;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NetworkDeviceRepositoryAdapter implements NetworkDeviceRepositoryPort {

    private final JpaNetworkDeviceRepository jpaNetworkDeviceRepository;
    private final NetworkDevicePersistenceMapper networkDevicePersistenceMapper;
    
    @Override
    public NetworkDevice findById(UUID id) {
        return networkDevicePersistenceMapper.toDomain(
            jpaNetworkDeviceRepository.findById(id).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public PageResult<NetworkDevice> search(String name, UUID facilityId, PageQuery page) {
        Specification<NetworkDeviceEntity> spec = Specification.allOf(
            NetworkDeviceSpecification.facilityIs(facilityId),
            NetworkDeviceSpecification.nameContain(name)
        );

        Page<NetworkDeviceEntity> networkDevices = jpaNetworkDeviceRepository.findAll(spec, PageRequest.of(page.page(), page.size()));

        return new PageResult<NetworkDevice>(
            networkDevices.stream().map(networkDevicePersistenceMapper::toDomain).toList(),
            networkDevices.getNumber(),
            networkDevices.getSize(),
            networkDevices.getTotalElements(),
            networkDevices.getTotalPages()
        );
    }

    @Override
    public NetworkDevice save(NetworkDevice networkDevice) {
        NetworkDeviceEntity networkDeviceEntity = networkDevicePersistenceMapper.toEntity(networkDevice);
        NetworkDeviceEntity networkDeviceEntitySaved = jpaNetworkDeviceRepository.save(networkDeviceEntity);
        return networkDevicePersistenceMapper.toDomain(networkDeviceEntitySaved);
    }

    @Override
    public void deleteById(UUID id) {
        jpaNetworkDeviceRepository.deleteById(id);
    }
}
