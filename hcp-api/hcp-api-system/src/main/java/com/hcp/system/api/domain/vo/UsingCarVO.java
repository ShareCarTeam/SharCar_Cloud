package com.hcp.system.api.domain.vo;

import com.hcp.system.api.domain.UsingCar;
import com.hcp.system.api.domain.UsingPort;
import lombok.Data;

import java.util.List;
@Data
public class UsingCarVO extends UsingCar {
    private String province;
    private String city;
    private String regionName;

    /**
     * 站点名称
     */
    private String stationName;

    /**
     * 盒子端口List
     */
    private List<UsingPort> list;

}
