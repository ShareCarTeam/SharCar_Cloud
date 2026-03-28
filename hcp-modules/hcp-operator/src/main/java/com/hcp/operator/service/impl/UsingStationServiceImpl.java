package com.hcp.operator.service.impl;

import java.util.List;

import com.hcp.common.core.context.SecurityContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.UsingStationMapper;
import com.hcp.system.api.domain.UsingStation;
import com.hcp.operator.service.IUsingStationService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;
/**
 * 站点Service业务层处理
 *
 * @author hcp
 * @date 2024-08-06
 */
@Service
public class UsingStationServiceImpl implements IUsingStationService
{
    @Autowired
    private UsingStationMapper usingStationMapper;

    /**
     * 查询站点
     *
     * @param stationId 站点主键
     * @return 站点
     */
    @Override
    public UsingStation selectUsingStationByStationId(Long stationId)
    {
        return usingStationMapper.selectById(stationId);
    }

    /**
     * 查询站点列表-分页
     *
     * @param usingStation 站点
     * @return 站点
     */
    @Override
    public IPage<UsingStation> selectUsingStationPage(UsingStation usingStation)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return usingStationMapper.selectUsingStationList(mpPage,usingStation);
    }
    /**
     * 查询站点列表
     *
     * @param usingStation 站点
     * @return 站点
     */
    @Override
    public List<UsingStation> selectUsingStationList(UsingStation usingStation)
    {
        return usingStationMapper.selectUsingStationList(usingStation);  
    }

    /**
     * 新增站点
     *
     * @param usingStation 站点
     * @return 结果
     */

    @Override
    public int insertUsingStation(UsingStation usingStation)
    {
        usingStation.setUserId(SecurityContextHolder.getUserId());
        return usingStationMapper.insert(usingStation);
    }

    /**
     * 修改站点
     *
     * @param usingStation 站点
     = @return 结果
     */
    @Override
    public int updateUsingStation(UsingStation usingStation)
    {
        usingStation.setUserId(SecurityContextHolder.getUserId());
        return usingStationMapper.updateById(usingStation);
    }

    /**
     * 批量删除站点
     *
     * @param usingStationIds 需要删除的站点主键
     * @return 结果
     */
    @Override
    public int deleteUsingStationByStationIds(Long[] usingStationIds)
    {
        return usingStationMapper.deleteUsingStationByStationIds(usingStationIds);
    }

    /**
     * 删除站点信息
     *
     * @param stationId 站点主键
     * @return 结果
     */
    @Override
    public int deleteUsingStationByStationId(Long stationId)
    {
        return usingStationMapper.deleteById(stationId);
    }
}
