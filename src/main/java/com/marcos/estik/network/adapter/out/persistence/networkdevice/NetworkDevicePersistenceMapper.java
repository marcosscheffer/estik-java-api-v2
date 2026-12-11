package com.marcos.estik.network.adapter.out.persistence.networkdevice;

import org.mapstruct.Mapper;

import com.marcos.estik.network.domain.NetworkDevice;

@Mapper(componentModel = "spring")
public interface NetworkDevicePersistenceMapper {

    NetworkDeviceEntity toEntity(NetworkDevice networkDevice);

    NetworkDevice toDomain(NetworkDeviceEntity networkDevice);
    
}
