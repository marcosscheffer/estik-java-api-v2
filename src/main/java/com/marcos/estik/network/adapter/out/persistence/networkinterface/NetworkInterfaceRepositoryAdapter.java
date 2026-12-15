package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NetworkInterfaceRepositoryAdapter implements NetworkInterfaceRepositoryPort {

    private final JpaNetworkInterfaceRepository jpaNetworkInterfaceRepository;
    private final NetworkInterfacePersistenceMapper networkInterfacePersistenceMapper;


    @Override
    public NetworkInterface findById(UUID id) {
        return networkInterfacePersistenceMapper.toDomain(
            jpaNetworkInterfaceRepository.findById(id).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public PageResult<NetworkInterface> search(String equipament, UUID computerId, String ip, String mac, PageQuery page) {
        Specification<NetworkInterfaceEntity> spec = Specification.allOf(
            NetworkInterfaceSpecification.equipamentContain(equipament),
            NetworkInterfaceSpecification.computerIs(computerId),
            NetworkInterfaceSpecification.ipContain(ip),
            NetworkInterfaceSpecification.macContain(mac)
        );

        Page<NetworkInterfaceEntity> networkInterfaces = jpaNetworkInterfaceRepository.findAll(
            spec,
            PageRequest.of(page.page(), page.size())
        );
        
        return new PageResult<NetworkInterface>(
            networkInterfaces.stream().map(networkInterfacePersistenceMapper::toDomain).toList(),
            networkInterfaces.getNumber(),
            networkInterfaces.getSize(),
            networkInterfaces.getTotalElements(),
            networkInterfaces.getTotalPages()
        );
    }

    @Override
    public NetworkInterface save(NetworkInterface networkInterface) {
        NetworkInterfaceEntity networkInterfaceEntity = networkInterfacePersistenceMapper.toEntity(networkInterface);
        NetworkInterfaceEntity networkInterfaceEntitySaved = jpaNetworkInterfaceRepository.save(networkInterfaceEntity);
        return networkInterfacePersistenceMapper.toDomain(networkInterfaceEntitySaved);
    }

    @Override
    public NetworkInterface findByPortId(UUID portId) {
        NetworkInterfaceEntity networkInterfaceEntity = jpaNetworkInterfaceRepository.findByNetworkDevicePortId(portId).orElse(null);
        return networkInterfaceEntity == null ? null : networkInterfacePersistenceMapper.toDomain(networkInterfaceEntity);
    }

    @Override
    public void deleteById(UUID id) {
        jpaNetworkInterfaceRepository.deleteById(id);
    }

    @Override
    public Boolean existsByNetworkDevicePortIdOrLinkedDevicePortId(UUID id) {
        return jpaNetworkInterfaceRepository.existsByNetworkDevicePortIdOrLinkedDevicePortId(id, id);
    }
}
