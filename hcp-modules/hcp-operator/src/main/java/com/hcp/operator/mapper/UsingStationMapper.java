package com.hcp.operator.mapper;

import java.util.List;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.hcp.system.api.domain.UsingStation;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.mybatisplus.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Param;
/**
 * 站点Mapper接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface UsingStationMapper extends BaseMapperX<UsingStation>
{

    /**
     * 查询站点列表-分页
     *
     * @param usingStation 站点
     * @return 站点集合
     */
    IPage<UsingStation> selectUsingStationList(Page page,@Param("query") UsingStation usingStation);
    /**
     * 查询站点列表
     *
     * @param usingStation 站点
     * @return 站点集合
     */
    List<UsingStation> selectUsingStationList(@Param("query") UsingStation usingStation);

    /**
     * 批量删除站点
     *
     * @param stationIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteUsingStationByStationIds(Long[] stationIds);


    @InterceptorIgnore(tenantLine = "1")
    int deleteByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int insertStation(UsingStation record);
    @InterceptorIgnore(tenantLine = "1")
    int insertSelective(UsingStation record);
    @InterceptorIgnore(tenantLine = "1")
    UsingStation selectByPrimaryKey(Long id);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKeySelective(UsingStation record);
    @InterceptorIgnore(tenantLine = "1")
    int updateByPrimaryKey(UsingStation record);
}
