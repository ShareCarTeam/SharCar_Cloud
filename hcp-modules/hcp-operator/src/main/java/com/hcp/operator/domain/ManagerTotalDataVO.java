package com.hcp.operator.domain;

import com.hcp.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ManagerTotalDataVO {


    @ApiModelProperty("总收益")
    @Excel(name = "总收益")
    private BigDecimal sumSales;

    @Excel(name = "实际收益")
    @ApiModelProperty("实际收益")
    private BigDecimal realSales;

    @Excel(name = "订单退款")
    @ApiModelProperty("订单退款")
    private BigDecimal reSales;

    @Excel(name = "使用费")
    @ApiModelProperty("使用费")
    private BigDecimal useFee;

    @Excel(name = "服务费")
    @ApiModelProperty("服务费")
    private BigDecimal serviceFee;

    @Excel(name = "订单数量")
    @ApiModelProperty("订单数量")
    private Integer sumCount;

    @Excel(name = "使用次数")
    @ApiModelProperty("使用次数")
    private Integer useTimes;

    @Excel(name = "使用时长")
    @ApiModelProperty("使用时长")
    private String realHour;

    @Excel(name = "总使用里程")
    @ApiModelProperty(name = "总使用里程")
    private BigDecimal totalDistance;

    @Excel(name = "车辆总数")
    @ApiModelProperty(name = "车辆总数")
    private Integer totalNumbers;

    @Excel(name = "运行车辆")
    @ApiModelProperty(name = "运行中")
    private Integer onLine;

    @Excel(name = "停止车辆")
    @ApiModelProperty(name = "停止")
    private Integer offLine;
}
