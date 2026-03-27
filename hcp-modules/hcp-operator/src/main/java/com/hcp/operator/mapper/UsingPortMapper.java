package com.hcp.operator.mapper;

import java.util.List;
import com.hcp.system.api.domain.UsingPort;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.mybatisplus.mapper.BaseMapperX;
import com.hcp.system.api.domain.vo.PilePortVO;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import org.apache.ibatis.annotations.Param;

/**
 * 车辆端口Mapper接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface UsingPortMapper extends BaseMapperX<UsingPort>
{
    /**
     * 查询车辆端口列表-分页
     *
     * @param usingPort 车辆端口
     * @return 车辆端口集合
     */
    IPage<UsingPort> selectChargingPortList(Page page, @Param("query") UsingPort usingPort);
    /**
     * 查询车辆端口列表
     *
     * @param usingPort 车辆端口
     * @return 车辆端口集合
     */
    List<UsingPort> selectChargingPortList(@Param("query") UsingPort usingPort);

    /**
     * 批量删除车辆端口
     *
     * @param portIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteChargingPortByPortIds(Long[] portIds);

    UsingPort selectPort(@Param("carId") String carId, @Param("box") String box);

    List<PilePortVO> queryPortInfoVo(BoxInfoReqVO boxInfoReqVO);

    UsingPort selectByPrimaryKey(Long portId);

    int updateByPrimaryKey(UsingPort usingPort);
}
