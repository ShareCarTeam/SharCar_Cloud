package com.hcp.operator.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class QueryUsingCarVo  {

    private int pageNum;
    private int pageSize;

    @ApiModelProperty(value = "用户")
    private Long userId;

    @ApiModelProperty(value = "设备类型")
    private String deviceType;

    @ApiModelProperty(value = "车辆编号")
    private String carId;

    @ApiModelProperty(value = "车辆状态/启动禁用")
    private String carStatus;

    @ApiModelProperty(value = "运行状态")
    private String runningStatus;

    @ApiModelProperty(value = "盒子状态")
    private String boxStatus;

    private String stationId;

    private String stationName;

    @ApiModelProperty(value = "是否急停")
    private String stopStatus;

    private String startTime;

    private String endTime;

    private String keyWord;

}
