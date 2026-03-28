package com.hcp.operator.websocket.bean;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class MessageDto {

    /**
     * 使用状态，1是使用中 2订单取消了
     */
    private Short statusCode = 1;

    /**
     * 已使用路程
     */
    private BigDecimal hasUsingDistance;

    /**
     * 服务费用
     */
    private BigDecimal serviceFee;

    /**
     * 使用费用
     */
    private BigDecimal useFee;

    /**
     * 总费用
     */
    private BigDecimal totalFee;

    /**
     * 累计使用时间，单位：分钟
     */
    private Integer useMin;

    /**
     * 估算剩余使用时间,单位：分钟
     */
    private Integer preEndMin;

    /**
     * soc
     */
    private Integer soc;

    /**
     * 开始时间
     */
    private String startTime;

    private String portName;
}
