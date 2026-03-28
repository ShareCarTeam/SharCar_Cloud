package com.hcp.operator.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.HlhtUseOrderInfoMapper;
import com.hcp.operator.domain.HlhtUseOrderInfo;
import com.hcp.operator.service.IHlhtUseOrderInfoService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;

/**
 * 站点使用订单信息Service业务层处理
 *
 * @author hcp
 * @date 2024-08-11
 */
@Service
public class HlhtUseOrderInfoServiceImpl implements IHlhtUseOrderInfoService
{
    @Autowired
    private HlhtUseOrderInfoMapper hlhtUseOrderInfoMapper;

    /**
     * 查询站点使用订单信息
     *
     * @param orderNo 站点使用订单信息主键
     * @return 站点使用订单信息
     */
    @Override
    public HlhtUseOrderInfo selectHlhtUseOrderInfoByOrderNo(String orderNo)
    {
        return hlhtUseOrderInfoMapper.selectById(orderNo);
    }

    /**
     * 查询站点使用订单信息列表-分页
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息
     */
    @Override
    public IPage<HlhtUseOrderInfo> selectHlhtUseOrderInfoPage(HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return hlhtUseOrderInfoMapper.selectHlhtUseOrderInfoList(mpPage,hlhtUseOrderInfo);
    }
    /**
     * 查询站点使用订单信息列表
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息
     */
    @Override
    public List<HlhtUseOrderInfo> selectHlhtUseOrderInfoList(HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        return hlhtUseOrderInfoMapper.selectHlhtUseOrderInfoList(hlhtUseOrderInfo);
    }

    /**
     * 新增站点使用订单信息
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 结果
     */

    @Override
    public int insertHlhtUseOrderInfo(HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        return hlhtUseOrderInfoMapper.insert(hlhtUseOrderInfo);
    }

    /**
     * 修改站点使用订单信息
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 结果
     */
    @Override
    public int updateHlhtUseOrderInfo(HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        return hlhtUseOrderInfoMapper.updateById(hlhtUseOrderInfo);
    }

    /**
     * 批量删除站点使用订单信息
     *
     * @param orderNos 需要删除的站点使用订单信息主键
     * @return 结果
     */
    @Override
    public int deleteHlhtUseOrderInfoByOrderNos(String[] orderNos)
    {
        return hlhtUseOrderInfoMapper.deleteHlhtUseOrderInfoByOrderNos(orderNos);
    }

    /**
     * 删除站点使用订单信息信息
     *
     * @param orderNo 站点使用订单信息主键
     * @return 结果
     */
    @Override
    public int deleteHlhtUseOrderInfoByOrderNo(String orderNo)
    {
        return hlhtUseOrderInfoMapper.deleteById(orderNo);
    }
}
