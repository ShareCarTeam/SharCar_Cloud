package com.hcp.system.api.domain.vo;

import lombok.Data;

import java.util.List;
@Data
public class BoxDetailVo {
    private String province;
    private String city;
    private String regionName;

    private String address;

    private String boxName;
    private String stationId;

    /**
     * 使用小车站点名称
     */
    private String stationName;

    private String parkCarInfo;

    private Integer maxPower;


    private float startTime;

    private float endTime;

    /**
     * 使用费用
     */
    private Float price;

    /**
     * 使用服务费
     */
    private Float servicePrice;

    private Float hours;

    private String url;

    /**
     * 经度
     */
    private float lat;

    /**
     * 维度
     */
    private float lng;

    /**
     * 总数量
     */
    private Integer totalNum = 0;

    /**
     * 空闲数量
     */
    private Integer notBusyNum = 0;

    /**
     * 站点盒子列表
     */
    private List<BoxPileVo> boxList;

    private int isHlht;
    private String hlhtId;

}
