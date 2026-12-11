package com.marcos.estik.network.adapter.out.persistence.networkdeviceport;

import org.mapstruct.Mapper;

import com.marcos.estik.network.domain.NetworkDevicePort;

@Mapper(componentModel = "spring")
public interface NetworkDevicePortPersistenceMapper {
    NetworkDevicePortEntity toEntity(NetworkDevicePort networkDevicePort);

    NetworkDevicePort toDomain(NetworkDevicePortEntity networkDevicePort);
    
}
