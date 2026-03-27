package com.hcp.operator.service;

import java.math.BigDecimal;
import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.operator.domain.ManagerTotalDataVO;
import com.hcp.operator.domain.QueryChargePileVo;
import com.hcp.system.api.domain.UsingOrder;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 使用订单Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IUsingOrderService
{
    /**
     * 查询使用订单
     *
     * @param orderId 使用订单主键
     * @return 使用订单
     */
    UsingOrder selectUsingOrderByOrderId(String orderId);
    AjaxResult selectUsingOrderByOrderNumber(String orderNumber);

    /**
     * 查询使用订单列表-分页
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    IPage<UsingOrder> selectUsingOrderPage(UsingOrder usingOrder);
    /**
     * 查询使用订单列表
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    List<UsingOrder> selectUsingOrderList(UsingOrder usingOrder);

    /**
     * 新增使用订单
     *
     * @param usingOrder 使用订单
     * @return 结果
     */
    int insertUsingOrder(UsingOrder usingOrder);

    /**
     * 修改使用订单
     *
     * @param usingOrder 使用订单
     * @return 结果
     */
    int updateUsingOrder(UsingOrder usingOrder);

    /**
     * 批量删除使用订单
     *
     * @param orderIds 需要删除的使用订单主键集合
     * @return 结果
     */
    int deleteUsingOrderByOrderIds(String[] orderIds);

    /**
     * 删除使用订单信息
     *
     * @param orderId 使用订单主键
     * @return 结果
     */
    int deleteUsingOrderByOrderId(String orderId);


    /**
     * @Author adl
     * @Description 经营管理 首页数据统计
     * @Date 2024/8/6 19:00
     * @Param [params]
     */
    ManagerTotalDataVO getManageTotalData(QueryChargePileVo pileVo);

    //生成订单信息
    UsingOrder startUseOrder(String carId, String box, Long userId, BigDecimal amount, Integer hour);

    //使用停止
    void stopUsingOrder(String carId, String box);

    //结算订单信息
    void handleOrderInfo(String orderId, Double usingDistance, BigDecimal totalAmount, BigDecimal useFee, BigDecimal serviceFee, String startTime, String endTime, String stopReason);
    //更新订单启动信息
    void updateOrderStart(String orderId, String carId, String box, String startResult, String failReason);
    //更新订单结束
    void updateOrderStop(String carId, String box, String stopResult, String failReason);
    //更新订单实时数据
    void handleUsingHeartBeat(String orderId, String soc, Double usingDistance, BigDecimal usePrice);

    Page<UsingOrder> queryOrderList(UsingOrder usingOrder);
}
