package com.marcos.estik.network.adapter.out.computer;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.marcos.estik.computer.application.view.ComputerView;
import com.marcos.estik.network.application.view.NetworkComputerInfo;

@Mapper(componentModel = "spring")
public interface NetworkComputerMapper {

    @Mapping(target = ".", source = "computer")
    NetworkComputerInfo toInfo(ComputerView computer);
    
}
