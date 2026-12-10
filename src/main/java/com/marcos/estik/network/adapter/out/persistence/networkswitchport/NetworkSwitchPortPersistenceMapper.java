package com.marcos.estik.network.adapter.out.persistence.networkswitchport;

import org.mapstruct.Mapper;

import com.marcos.estik.network.domain.NetworkSwitchPort;

@Mapper(componentModel = "spring")
public interface NetworkSwitchPortPersistenceMapper {
    NetworkSwitchPortEntity toEntity(NetworkSwitchPort networkSwitchPort);

    NetworkSwitchPort toDomain(NetworkSwitchPortEntity networkSwitchPort);
    
}
