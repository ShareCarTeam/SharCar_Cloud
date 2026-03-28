package com.hcp.operator.domain;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hcp.common.core.annotation.Excel;
import com.hcp.common.core.web.domain.TenantEntity;
import lombok.Data;

/**
 * 站点使用订单信息对象 hlht_use_order_info
 *
 * @author hcp
 * @date 2024-08-11
 */
@Data
@TableName("hlht_use_order_info")
public class HlhtUseOrderInfo extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 使用订单号 */
    @TableId
    private String orderNo;

    /** 接口唯一标识 */
    @Excel(name = "接口唯一标识")
    private String connectorId;

    /** 运营商ID */
    @Excel(name = "运营商ID")
    private String operatorId;

    /** 站点ID */
    @Excel(name = "站点ID")
    private String stationId;

    /** 设备ID */
    @Excel(name = "设备ID")
    private String equipmentId;

    /** 设备所属方ID */
    @Excel(name = "设备所属方ID")
    private String equipmentOwnerId;

    /** 车牌号 */
    @Excel(name = "车牌号")
    private String licensePlate;

    /** 车辆唯一识别码 */
    @Excel(name = "车辆唯一识别码")
    private String vin;

    /** 使用开始SOC */
    @Excel(name = "使用开始SOC")
    private BigDecimal startSoc;

    /** 使用结束SOC */
    @Excel(name = "使用结束SOC")
    private BigDecimal endSoc;

    /** 本单开始使用时间 */
    @Excel(name = "本单开始使用时间")
    private String startTime;

    /** 结束使用时间 */
    @Excel(name = "结束使用时间")
    private String endTime;

    /** 推送时间 */
    @Excel(name = "推送时间")
    private String pushTimeStamp;

    /** 总使用费 */
    @Excel(name = "总使用费")
    private BigDecimal totalUseMoney;

    /** 总服务费 */
    @Excel(name = "总服务费")
    private BigDecimal totalSeviceMoney;

    /** 累计总金额 */
    @Excel(name = "累计总金额")
    private BigDecimal totalMoney;

    /** 累计里程 */
    @Excel(name = "累计里程")
    private BigDecimal totalDistance;

    /** 结束原因 */
    @Excel(name = "结束原因")
    private Integer stopReason;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;
}
