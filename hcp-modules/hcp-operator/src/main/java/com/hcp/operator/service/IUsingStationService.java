package com.hcp.operator.service;

import java.util.List;
import com.hcp.system.api.domain.UsingStation;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 站点Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IUsingStationService
{
    /**
     * 查询站点
     *
     * @param stationId 站点主键
     * @return 站点
     */
    UsingStation selectUsingStationByStationId(Long stationId);

    /**
     * 查询站点列表-分页
     *
     * @param usingStation 站点
     * @return 站点集合
     */
    IPage<UsingStation> selectUsingStationPage(UsingStation usingStation);
    /**
     * 查询站点列表
     *
     * @param usingStation 站点
     * @return 站点集合
     */
    List<UsingStation> selectUsingStationList(UsingStation usingStation);

    /**
     * 新增站点
     *
     * @param usingStation 站点
     * @return 结果
     */
    int insertUsingStation(UsingStation usingStation);

    /**
     * 修改站点
     *
     * @param usingStation 站点
     * @return 结果
     */
    int updateUsingStation(UsingStation usingStation);

    /**
     * 批量删除站点
     *
     * @param stationIds 需要删除的站点主键集合
     * @return 结果
     */
    int deleteUsingStationByStationIds(Long[] stationIds);

    /**
     * 删除站点信息
     *
     * @param stationId 站点主键
     * @return 结果
     */
    int deleteUsingStationByStationId(Long stationId);
}
