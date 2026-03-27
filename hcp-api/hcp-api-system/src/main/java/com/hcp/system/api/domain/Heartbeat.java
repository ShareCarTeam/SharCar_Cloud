package com.hcp.system.api.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hcp.common.core.annotation.Excel;
import com.hcp.common.core.web.domain.TenantEntity;
import lombok.Builder;
import lombok.Data;

/**
 * 盒子心跳数据对象 c_heartbeat
 *
 * @author hcp
 * @date 2024-08-06
 */
@Data
@TableName("c_heartbeat")
@Builder
public class Heartbeat extends TenantEntity
{
    private static final long serialVersionUID = 1L;

    /** 小车ID */
    @TableId
    @Excel(name = "小车ID")
    private String carId;

    /** 盒子端口 */
    @Excel(name = "盒子端口")
    private String deviceId;

    /** 端口状态 */
    @Excel(name = "端口状态")
    private String chargestate;

    /** 源数据 */
    @Excel(name = "源数据")
    private String sourcemsg;




}
