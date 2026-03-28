package com.hcp.operator.service;

import java.util.List;
import com.hcp.operator.domain.HlhtUseOrderInfo;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 站点使用订单信息Service接口
 *
 * @author hcp
 * @date 2024-08-11
 */
public interface IHlhtUseOrderInfoService
{
    /**
     * 查询站点使用订单信息
     *
     * @param orderNo 站点使用订单信息主键
     * @return 站点使用订单信息
     */
    HlhtUseOrderInfo selectHlhtUseOrderInfoByOrderNo(String orderNo);

    /**
     * 查询站点使用订单信息列表-分页
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息集合
     */
    IPage<HlhtUseOrderInfo> selectHlhtUseOrderInfoPage(HlhtUseOrderInfo hlhtUseOrderInfo);
    /**
     * 查询站点使用订单信息列表
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息集合
     */
    List<HlhtUseOrderInfo> selectHlhtUseOrderInfoList(HlhtUseOrderInfo hlhtUseOrderInfo);

    /**
     * 新增站点使用订单信息
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 结果
     */
    int insertHlhtUseOrderInfo(HlhtUseOrderInfo hlhtUseOrderInfo);

    /**
     * 修改站点使用订单信息
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 结果
     */
    int updateHlhtUseOrderInfo(HlhtUseOrderInfo hlhtUseOrderInfo);

    /**
     * 批量删除站点使用订单信息
     *
     * @param orderNos 需要删除的站点使用订单信息主键集合
     * @return 结果
     */
    int deleteHlhtUseOrderInfoByOrderNos(String[] orderNos);

    /**
     * 删除站点使用订单信息信息
     *
     * @param orderNo 站点使用订单信息主键
     * @return 结果
     */
    int deleteHlhtUseOrderInfoByOrderNo(String orderNo);
}
