package com.hcp.simulator.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Schema(description = "端口使用状态信息")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsingInfoDTO {

    @Schema(description = "车辆ID")
    private String carId;

    @Schema(description = "端口-设备ID")
    private String deviceId;

    @Schema(description = "端口状态0空闲1使用2预约3正在启动使用10启动失败05使用故障")
    private Long gunStatus;

    @Schema(description = "soc")
    private Float soc;

    @Schema(description = "使用路程")
    private Double usingDistance;

    @Schema(description = "使用费用")
    private BigDecimal usePrice;

    @Schema(description = "服务费")
    private BigDecimal serviceFee;

    @Schema(description = "开始时间")
    private Date startTime;

    @Schema(description = "结束时间")
    private Date endTime;

}
