package com.hcp.operator.mapper;

import java.util.HashMap;
import java.util.List;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.hcp.operator.domain.PileTotalResult;
import com.hcp.operator.domain.QueryChargePileVo;
import com.hcp.system.api.domain.UsingPile;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.mybatisplus.mapper.BaseMapperX;
import com.hcp.system.api.domain.vo.*;
import org.apache.ibatis.annotations.Param;
/**
 * 使用车辆Mapper接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface UsingPileMapper extends BaseMapperX<UsingPile>
{

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingPile 使用车辆
     * @return 使用车辆集合
     */
    IPage<UsingPile> selectChargingPileList(Page page,@Param("query") UsingPile usingPile);
    /**
     * 查询使用车辆列表
     *
     * @param usingPile 使用车辆
     * @return 使用车辆集合
     */
    List<UsingPile> selectChargingPileList(@Param("query") UsingPile usingPile);

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteChargingPileByPileIds(String[] carIds);

    IPage<PileTotalResult>  getChargeTotal(Page page, @Param("pileVo") QueryChargePileVo vo);

    List<PileTotalResult>  getChargeTotal( @Param("pileVo") QueryChargePileVo vo);

    //忽略租户查询车辆信息
    @InterceptorIgnore(tenantLine = "1")
    UsingPile getById(@Param("pileId") String carId);

    List<BoxVO> queryPlotInfoByVo(BoxInfoReqVO boxInfoReqVO);

    @InterceptorIgnore(tenantLine = "1")
    Page<BoxVO> queryPlotInfoByPage(@Param("page") Page page,@Param("plotInfoReqVO") BoxInfoReqVO boxInfoReqVO);

    UsingPileVO queryChargingPileData(String carId);
    @InterceptorIgnore(tenantLine = "1")
    BoxDetailVo queryPlotDetailById(String boxId);
    @InterceptorIgnore(tenantLine = "1")
    List<BoxPileVo> queryPileListById(@Param("map") HashMap<String, String> map);
    @InterceptorIgnore(tenantLine = "1")
    int deleteByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int insertPile(UsingPile record);
    @InterceptorIgnore(tenantLine = "1")
    int insertSelective(UsingPile record);
    @InterceptorIgnore(tenantLine = "1")
    UsingPile selectByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKeySelective(UsingPile record);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKey(UsingPile record);
}
