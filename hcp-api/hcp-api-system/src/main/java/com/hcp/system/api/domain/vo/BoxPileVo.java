package com.hcp.system.api.domain.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class BoxPileVo implements Serializable {
    /**
     * 盒子编号
     */
    private String boxNo;

    private int maxPower;

    /**
     * 总数
     */
    private int totalNum;

    /**
     * 空闲数量
     */
    private int notBusyNum;

    /**
     * 使用费用
     */
    private float price;

    /**
     * 使用服务费
     */
    private float servicePrice;

    private float hours;
    private int isHlht;
    private String hlhdId;


}
