package com.hcp.simulator.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 使用订单对象 c_using_order
 *
 * @author hcp
 * @date 2024-08-06
 */
@Data
@Schema(description = "使用订单DTO")
public class UsingOrderDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "订单编号")
    private String orderId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "车辆ID")
    private String carId;

    @Schema(description = "端口-设备ID")
    private String deviceId;

}
