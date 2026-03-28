package com.hcp.system.api.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @className: com.hcp.system.api.domain.vo.MonthTotalRspVO
 * @author: lv lu
 * @create: 2023-11-14 1:04
 * @description: 月度统计返回VO
 */
@Data
public class MonthTotalRspVO {
    @ApiModelProperty("使用里程")
    private String useDistance;

    @ApiModelProperty("使用金额")
    private String useAmount;

    @ApiModelProperty("使用时长")
    private String useTime;
}
