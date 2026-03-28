package com.hcp.operator.mapper;

import java.util.HashMap;
import java.util.List;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.hcp.operator.domain.CarTotalResult;
import com.hcp.operator.domain.QueryUsingCarVo;
import com.hcp.system.api.domain.UsingCar;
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
public interface UsingCarMapper extends BaseMapperX<UsingCar>
{

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingCar 使用车辆
     * @return 使用车辆集合
     */
    IPage<UsingCar> selectUsingCarList(Page page,@Param("query") UsingCar usingCar);
    /**
     * 查询使用车辆列表
     *
     * @param usingCar 使用车辆
     * @return 使用车辆集合
     */
    List<UsingCar> selectUsingCarList(@Param("query") UsingCar usingCar);

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteUsingCarByCarIds(String[] carIds);

    IPage<CarTotalResult>  getUseTotal(Page page, @Param("carVo") QueryUsingCarVo vo);

    List<CarTotalResult>  getUseTotal( @Param("carVo") QueryUsingCarVo vo);

    //忽略租户查询车辆信息
    @InterceptorIgnore(tenantLine = "1")
    UsingCar getById(@Param("carId") String carId);

    List<BoxVO> queryBoxInfoByVo(BoxInfoReqVO boxInfoReqVO);

    @InterceptorIgnore(tenantLine = "1")
    Page<BoxVO> queryBoxInfoByPage(@Param("page") Page page,@Param("boxInfoReqVO") BoxInfoReqVO boxInfoReqVO);

    UsingCarVO queryUsingCarData(String carId);
    @InterceptorIgnore(tenantLine = "1")
    BoxDetailVo queryBoxDetailById(String boxId);
    @InterceptorIgnore(tenantLine = "1")
    List<BoxCarVo> queryCarListById(@Param("map") HashMap<String, String> map);
    @InterceptorIgnore(tenantLine = "1")
    int deleteByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int insertCar(UsingCar record);
    @InterceptorIgnore(tenantLine = "1")
    int insertSelective(UsingCar record);
    @InterceptorIgnore(tenantLine = "1")
    UsingCar selectByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKeySelective(UsingCar record);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKey(UsingCar record);
}
