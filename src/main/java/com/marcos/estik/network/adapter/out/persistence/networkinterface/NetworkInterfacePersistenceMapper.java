package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import org.mapstruct.Mapper;

import com.marcos.estik.network.domain.NetworkInterface;

@Mapper(componentModel = "spring")
public interface NetworkInterfacePersistenceMapper {

    NetworkInterfaceEntity toEntity(NetworkInterface networkInterface);

    NetworkInterface toDomain(NetworkInterfaceEntity networkInterface);
    
}
