package com.marcos.estik.network.adapter.out.facility;

import org.mapstruct.Mapper;

import com.marcos.estik.facility.domain.Facility;
import com.marcos.estik.network.application.view.NetworkFacilityInfo;

@Mapper(componentModel = "spring")
public interface NetworkFacilityMapper {

    NetworkFacilityInfo toInfo(Facility facility);
    
}
