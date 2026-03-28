package com.hcp.operator.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.HeartbeatMapper;
import com.hcp.system.api.domain.Heartbeat;
import com.hcp.operator.service.IHeartbeatService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;
/**
 * 车辆心跳数据Service业务层处理
 *
 * @author hcp
 * @date 2024-08-06
 */
@Service
public class HeartbeatServiceImpl implements IHeartbeatService
{
    @Autowired
    private HeartbeatMapper heartbeatMapper;

    /**
     * 查询车辆心跳数据
     *
     * @param carId 车辆心跳数据主键
     * @return 车辆心跳数据
     */
    @Override
    public Heartbeat selectHeartbeatByCarId(String carId)
    {
        return heartbeatMapper.selectById(carId);
    }

    /**
     * 查询车辆心跳数据列表-分页
     *
     * @param heartbeat 车辆心跳数据
     * @return 车辆心跳数据
     */
    @Override
    public IPage<Heartbeat> selectHeartbeatPage(Heartbeat heartbeat)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return heartbeatMapper.selectHeartbeatList(mpPage,heartbeat);
    }
    /**
     * 查询车辆心跳数据列表
     *
     * @param heartbeat 车辆心跳数据
     * @return 车辆心跳数据
     */
    @Override
    public List<Heartbeat> selectHeartbeatList(Heartbeat heartbeat)
    {
        return heartbeatMapper.selectHeartbeatList(heartbeat);
    }

    /**
     * 新增车辆心跳数据
     *
     * @param heartbeat 车辆心跳数据
     * @return 结果
     */

    @Override
    public int insertHeartbeat(Heartbeat heartbeat)
    {
        return heartbeatMapper.insert(heartbeat);
    }

    /**
     * 修改车辆心跳数据
     *
     * @param heartbeat 车辆心跳数据
     * @return 结果
     */
    @Override
    public int updateHeartbeat(Heartbeat heartbeat)
    {
        Heartbeat selected = heartbeatMapper.getById(heartbeat.getCarId());
        if (null == selected){
            return heartbeatMapper.insertHeartBeat(heartbeat);
        }
        return heartbeatMapper.updateByPrimaryKey(heartbeat);
    }

    /**
     * 批量删除车辆心跳数据
     *
     * @param carIds 需要删除的车辆心跳数据主键
     * @return 结果
     */
    @Override
    public int deleteHeartbeatByCarIds(String[] carIds)
    {
        return heartbeatMapper.deleteHeartbeatByCarIds(carIds);
    }

    /**
     * 删除车辆心跳数据信息
     *
     * @param carId 车辆心跳数据主键
     * @return 结果
     */
    @Override
    public int deleteHeartbeatByCarId(String carId)
    {
        return heartbeatMapper.deleteById(carId);
    }
}
