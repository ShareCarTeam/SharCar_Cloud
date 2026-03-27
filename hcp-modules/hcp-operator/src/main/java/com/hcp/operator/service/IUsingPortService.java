package com.hcp.operator.service;

import java.util.List;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.system.api.domain.vo.PilePortVO;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;

/**
 * 车辆端口Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IUsingPortService
{
    /**
     * 查询车辆端口
     *
     * @param portId 车辆端口主键
     * @return 车辆端口
     */
    UsingPort selectUsingPortByPortId(Long portId);

    /**
     * 查询车辆端口列表-分页
     *
     * @param usingPort 车辆端口
     * @return 车辆端口集合
     */
    IPage<UsingPort> selectUsingPortPage(UsingPort usingPort);
    /**
     * 查询车辆端口列表
     *
     * @param usingPort 车辆端口
     * @return 车辆端口集合
     */
    List<UsingPort> selectUsingPortList(UsingPort usingPort);

    /**
     * 新增车辆端口
     *
     * @param usingPort 车辆端口
     * @return 结果
     */
    int insertUsingPort(UsingPort usingPort);

    /**
     * 修改车辆端口
     *
     * @param usingPort 车辆端口
     * @return 结果
     */
    int updateUsingPort(UsingPort usingPort);

    /**
     * 批量删除车辆端口
     *
     * @param portIds 需要删除的车辆端口主键集合
     * @return 结果
     */
    int deleteUsingPortByPortIds(Long[] portIds);

    /**
     * 删除车辆端口信息
     *
     * @param portId 车辆端口主键
     * @return 结果
     */
    int deleteUsingPortByPortId(Long portId);

    AjaxResult switchPort(Integer id, Integer type);

    /**
     * 更新插枪状态
     * @param carId 车辆Id
     * @param box 接口编号
     * @param gunInsert 插枪状态 1 插枪  拔枪
     */
    void updateGunStatus(String carId, String box, String gunInsert);

    List<PilePortVO> queryPortInfoVo(BoxInfoReqVO boxInfoReqVO);

    List<UsingPort> selectPortByCarId(String carId);
}
