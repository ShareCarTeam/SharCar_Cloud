package com.hcp.operator.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hcp.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CarTotalResult implements Serializable {

    @ApiModelProperty("盒子状态")
    private String boxStatus;

    @Excel(name = "车辆编号")
    @ApiModelProperty("车辆编号")
    private String carId;

    @ApiModelProperty("站点编号")
    private String stationId;

    @Excel(name = "站点名称")
    @ApiModelProperty("站点名称")
    private String stationName;

    @Excel(name = "车辆名称")
    @ApiModelProperty("车辆名称")
    private String carName;

    @ApiModelProperty("代理商id")
    private String userId;

    @Excel(name = "运行状态")
    @ApiModelProperty("运行状态 ")
    private String runningStatus;

    @Excel(name = "使用时长")
    @ApiModelProperty("使用时长")
    private String useTotalHour;

    @Excel(name = "服务费")
    @ApiModelProperty("服务费")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal serviceFee;

    @Excel(name = "使用费用")
    @ApiModelProperty("使用费用")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal useFee;

    @Excel(name = "总费用")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @ApiModelProperty("总费用")
    private BigDecimal totalAmount;

    @Excel(name = "使用次数")
    @ApiModelProperty("使用次数")
    private Integer useTotalTimes;
}
