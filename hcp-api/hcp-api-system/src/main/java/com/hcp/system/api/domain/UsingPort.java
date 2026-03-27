package com.hcp.system.api.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hcp.common.core.annotation.Excel;
import com.hcp.common.core.web.domain.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 盒子端口对象 c_using_port
 *
 * @author hcp
 * @date 2024-08-06
 */
@Data
@TableName("c_using_port")
@Schema(description = "盒子端口实体类")
public class UsingPort extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 端口编号 */
    @TableId
    @Schema(description = "端口ID")
    private Long portId;

    /** 用户ID */
    private String userId;

    /** 盒子状态 */
    @Excel(name = "盒子状态")
    @Schema(description = "盒子状态(N是未使用 Y 在使用 F是故障)")
    private String state;

    /** 端口名 */
    @Excel(name = "端口名")
    @Schema(description = "端口名")
    private String name;

    /** 车辆ID */
    @Excel(name = "车辆ID")
    @Schema(description = "车辆ID")
    private String carId;

    /** 放入遥控 */
    @Excel(name = "放入遥控")
    @Schema(description = "放入遥控")
    private String gunInsert;

    /** 车辆状态 */
    @Excel(name = "车辆状态")
    @Schema(description = "车辆状态(0空闲1使用2预约3正在启动使用10启动失败05使用故障)")
    private Long gunStatus;

    /** 是否可以使用 */
    @Excel(name = "是否可以使用")
    @Schema(description = "是否可以使用(0可用1不可用)")
    private Long canUse;

    /** 故障码 */
    @Schema(description = "故障码")
    private Long faultCode;

    /** 故障原因 */
    @Excel(name = "故障原因")
    @Schema(description = "故障原因")
    private String faultReason;

    /** 故障时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "故障时间", width = 30, dateFormat = "yyyy-MM-dd")
    @Schema(description = "故障时间")
    private Date faultTime;

    /** 二维码 */
    @Excel(name = "二维码")
    @Schema(description = "二维码")
    private String qrCode;

    /** 互联互通 */
    @Excel(name = "互联互通")
    @Schema(description = "是否为互联互通")
    private Long isHlht;

    /** 互联互通编号 */
    @Excel(name = "互联互通编号")
    @Schema(description = "互联互通编号")
    private String hlhtId;

    @Schema(description = "站点ID")
    @TableField(exist = false)
    private Long stationId;

    @Schema(description = "车辆运行状态，0 运行 1 离线")
    @TableField(exist = false)
    private Integer runningStatus;

    @Schema(description = "实际使用时长")
    @TableField(exist = false)
    private String realHour;

    @Schema(description = "使用次数")
    @TableField(exist = false)
    private Long useCount;

}
