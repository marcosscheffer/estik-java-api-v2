package com.marcos.estik.network.adapter.out.persistence.networkswitch;

import org.mapstruct.Mapper;

import com.marcos.estik.network.domain.NetworkSwitch;

@Mapper(componentModel = "spring")
public interface NetworkSwitchPersistenceMapper {

    NetworkSwitchEntity toEntity(NetworkSwitch networkSwitch);

    NetworkSwitch toDomain(NetworkSwitchEntity networkSwitch);
    
}
