package com.hcp.operator.service;

import java.util.List;
import com.hcp.system.api.domain.Heartbeat;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 车辆心跳数据Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IHeartbeatService
{
    /**
     * 查询车辆心跳数据
     *
     * @param carId 车辆心跳数据主键
     * @return 车辆心跳数据
     */
    Heartbeat selectHeartbeatByCarId(String carId);

    /**
     * 查询车辆心跳数据列表-分页
     *
     * @param heartbeat 车辆心跳数据
     * @return 车辆心跳数据集合
     */
    IPage<Heartbeat> selectHeartbeatPage(Heartbeat heartbeat);
    /**
     * 查询车辆心跳数据列表
     *
     * @param heartbeat 车辆心跳数据
     * @return 车辆心跳数据集合
     */
    List<Heartbeat> selectHeartbeatList(Heartbeat heartbeat);

    /**
     * 新增车辆心跳数据
     *
     * @param heartbeat 车辆心跳数据
     * @return 结果
     */
    int insertHeartbeat(Heartbeat heartbeat);

    /**
     * 修改车辆心跳数据
     *
     * @param heartbeat 车辆心跳数据
     * @return 结果
     */
    int updateHeartbeat(Heartbeat heartbeat);

    /**
     * 批量删除车辆心跳数据
     *
     * @param carIds 需要删除的车辆心跳数据主键集合
     * @return 结果
     */
    int deleteHeartbeatByCarIds(String[] carIds);

    /**
     * 删除车辆心跳数据信息
     *
     * @param carId 车辆心跳数据主键
     * @return 结果
     */
    int deleteHeartbeatByCarId(String carId);
}
