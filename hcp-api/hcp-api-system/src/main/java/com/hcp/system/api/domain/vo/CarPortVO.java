package com.hcp.system.api.domain.vo;

import lombok.Data;

@Data
public class CarPortVO {
    private Integer id;

    private String state;

    private String carId;

    private Integer carType;

    private Short deviceType;

    private float price;

    private float servicePrice;

    private float hours;
    private int isHlht;
    private String hlhdId;

}
