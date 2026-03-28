package com.hcp.operator.domain;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hcp.common.core.annotation.Excel;
import com.hcp.common.core.web.domain.TenantEntity;
import lombok.Data;

/**
 * 接口信息对象 hlht_connector_info
 *
 * @author hcp
 * @date 2024-08-11
 */
@Data
@TableName("hlht_connector_info")
public class HlhtConnectorInfo extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 接口编码 */
    @TableId
    private String connectorId;

    /** 接口类型 */
    @Excel(name = "接口类型")
    private String connectorType;

    /** 接口名称 */
    @Excel(name = "接口名称")
    private String connectorName;

    /** 车位号 */
    @Excel(name = "车位号")
    private String parkNo;

    /** 运营状态 */
    @Excel(name = "运营状态")
    private String opreateStatus;

    /** 运营时间 */
    @Excel(name = "运营时间")
    private String opreateHours;

    /** 设备接口分类 */
    @Excel(name = "设备接口分类")
    private String equipmentClassification;

    /** 设备ID */
    @Excel(name = "设备ID")
    private String equipmentId;



}
