package com.marcos.estik.network.application.view;

import java.util.List;

import com.marcos.estik.network.domain.NetworkSwitch;

public record NetworkSwitchView(
    NetworkSwitch networkSwitch,
    NetworkFacilityInfo faclity,
    List<NetworkSwitchPortInfo> ports
) {

}
