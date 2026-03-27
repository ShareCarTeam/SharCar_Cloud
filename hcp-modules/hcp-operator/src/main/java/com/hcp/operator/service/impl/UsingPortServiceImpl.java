package com.hcp.operator.service.impl;

import java.util.List;

import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.system.api.domain.vo.PilePortVO;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.UsingPortMapper;
import com.hcp.operator.service.IUsingPortService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;
/**
 * 车辆端口Service业务层处理
 *
 * @author hcp
 * @date 2024-08-06
 */
@Service
public class UsingPortServiceImpl implements IUsingPortService
{
    @Autowired
    private UsingPortMapper usingPortMapper;

    /**
     * 车辆端口 状态  N是未使用 Y 在使用 F是故障
     */
    public static final String PORT_STATE_N = "N";
    /**
     *  N是未使用 Y 在使用 F是故障
     */
    public static final String PORT_STATE_Y = "Y";
    /**
     *  N是未使用 Y 在使用 F是故障
     */
    public static final String PORT_STATE_F = "F";
    /**
     * 指令 1 开 0 关
     */
    public static final Integer SWITCH_CLOSE = 0;
    public static final Integer SWITCH_OPEN = 1;

    /**
     * 查询车辆端口
     *
     * @param portId 车辆端口主键
     * @return 车辆端口
     */
    @Override
    public UsingPort selectUsingPortByPortId(Long portId)
    {
        return usingPortMapper.selectByPrimaryKey(portId);
    }

    /**
     * 查询车辆端口列表-分页
     *
     * @param usingPort 车辆端口
     * @return 车辆端口
     */
    @Override
    public IPage<UsingPort> selectUsingPortPage(UsingPort usingPort)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return usingPortMapper.selectChargingPortList(mpPage,usingPort);
    }
    /**
     * 查询车辆端口列表
     *
     * @param usingPort 车辆端口
     * @return 车辆端口
     */
    @Override
    public List<UsingPort> selectUsingPortList(UsingPort usingPort)
    {
        return usingPortMapper.selectChargingPortList(usingPort);
    }

    /**
     * 新增车辆端口
     *
     * @param usingPort 车辆端口
     * @return 结果
     */

    @Override
    public int insertUsingPort(UsingPort usingPort)
    {
        return usingPortMapper.insert(usingPort);
    }

    /**
     * 修改车辆端口
     *
     * @param usingPort 车辆端口
     * @return 结果
     */
    @Override
    public int updateUsingPort(UsingPort usingPort)
    {
        return usingPortMapper.updateById(usingPort);
    }

    /**
     * 批量删除车辆端口
     *
     * @param portIds 需要删除的车辆端口主键
     * @return 结果
     */
    @Override
    public int deleteUsingPortByPortIds(Long[] portIds)
    {
        return usingPortMapper.deleteChargingPortByPortIds(portIds);
    }

    /**
     * 删除车辆端口信息
     *
     * @param portId 车辆端口主键
     * @return 结果
     */
    @Override
    public int deleteUsingPortByPortId(Long portId)
    {
        return usingPortMapper.deleteById(portId);
    }


    @Override
    public AjaxResult switchPort(Integer id, Integer type) {

        if (!SWITCH_CLOSE.equals(type) && !SWITCH_OPEN.equals(type)){
            return AjaxResult.error(-2, "端口操作状态值不对！");
        }
        UsingPort usingPort = usingPortMapper.selectById(id);
        if (null == usingPort) {
            return AjaxResult.error(-3, "端口不存在！");
        }
        // 开启，状态修改为未占用，关闭 修改为故障
        if (SWITCH_CLOSE.equals(type)) {
            usingPort.setState(PORT_STATE_F);
        }
        if (SWITCH_OPEN.equals(type)) {
            usingPort.setState(PORT_STATE_N);
        }
        usingPortMapper.updateById(usingPort);
        return AjaxResult.success();
    }

    @Override
    public void updateGunStatus(String carId, String box, String gunInsert) {
        UsingPort usingPort = usingPortMapper.selectPort(carId, box);
        assert usingPort !=null;
        usingPort.setGunInsert(gunInsert);
        usingPortMapper.updateByPrimaryKey(usingPort);
    }

    @Override
    public List<PilePortVO> queryPortInfoVo(BoxInfoReqVO boxInfoReqVO) {
        return usingPortMapper.queryPortInfoVo(boxInfoReqVO);
    }

    @Override
    public List<UsingPort> selectPortByCarId(String carId) {
        UsingPort port = new UsingPort();
        port.setCarId(carId);
        List<UsingPort> list = usingPortMapper.selectChargingPortList(port);
        return list;
    }
}
