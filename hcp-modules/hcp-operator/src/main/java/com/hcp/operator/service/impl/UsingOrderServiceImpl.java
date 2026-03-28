package com.hcp.operator.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.security.utils.SecurityUtils;
import com.hcp.operator.constant.UseStatus;
import com.hcp.operator.constant.FeeConstant;
import com.hcp.operator.constant.OrderState;
import com.hcp.operator.domain.ManagerTotalDataVO;
import com.hcp.operator.domain.QueryUsingCarVo;
import com.hcp.operator.mapper.*;
import com.hcp.operator.service.IUsingCarService;
import com.hcp.operator.service.IUsingPortService;
import com.hcp.operator.utils.RandomUtil;
import com.hcp.operator.websocket.WebSocket;
import com.hcp.operator.websocket.bean.MessageDto;
import com.hcp.system.api.RemoteSimulatorService;
import com.hcp.system.api.domain.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.service.IUsingOrderService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;
import org.springframework.transaction.annotation.Transactional;

/**
 * 使用订单Service业务层处理
 *
 * @author hcp
 * @date 2024-08-06
 */
@Slf4j
@Service
public class UsingOrderServiceImpl implements IUsingOrderService
{
    @Autowired
    private UsingOrderMapper usingOrderMapper;
    @Autowired
    private OrderLogMapper orderLogMapper;
    @Autowired
    private UsingPortMapper usingPortMapper;
    @Autowired
    private UsingCarMapper usingCarMapper;
    @Autowired
    private MemberMapper memberMapper;
    @Autowired
    private RemoteSimulatorService simulatorService;

    /**
     * 查询使用订单
     *
     * @param orderId 使用订单主键
     * @return 使用订单
     */
    @Override
    public UsingOrder selectUsingOrderByOrderId(String orderId)
    {
        return usingOrderMapper.selectById(orderId);
    }
    @Override
    public AjaxResult selectUsingOrderByOrderNumber(String orderNumber)
    {
        UsingOrder order = usingOrderMapper.selectUsingOrderByOrderNumber(orderNumber);
        if(Objects.isNull(order)){
            return AjaxResult.error("订单不存在");
        }
        // 查询订单日志数据
        List<OrderLog> logList = orderLogMapper.selectUsingOrderLogListByOrderNumber(orderNumber);
        if(CollUtil.isNotEmpty(logList)){
            logList.sort(Comparator.comparing(OrderLog::getCreateTime));
            order.setLogList(logList);
        }
        return AjaxResult.success(order);
    }

    /**
     * 查询使用订单列表-分页
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    @Override
    public IPage<UsingOrder> selectUsingOrderPage(UsingOrder usingOrder)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return usingOrderMapper.selectUsingOrderListPage(mpPage,usingOrder);
    }
    /**
     * 查询使用订单列表
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    @Override
    public List<UsingOrder> selectUsingOrderList(UsingOrder usingOrder)
    {
        return usingOrderMapper.selectUsingOrderList(usingOrder);
    }

    /**
     * 新增使用订单
     *
     * @param usingOrder 使用订单
     * @return 结果
     */
    @Override
    public int insertUsingOrder(UsingOrder usingOrder)
    {
        return usingOrderMapper.insert(usingOrder); 
    }

    /**
     * 修改使用订单
     *
     * @param usingOrder 使用订单
     * @return 结果
     */
    @Override
    public int updateUsingOrder(UsingOrder usingOrder)
    {
        return usingOrderMapper.updateById(usingOrder);
    }

    /**
     * 批量删除使用订单
     *
     * @param orderIds 需要删除的使用订单主键集合
     * @return 结果
     */
    @Override
    public int deleteUsingOrderByOrderIds(String[] orderIds)
    {
        return usingOrderMapper.deleteUsingOrderByOrderIds(orderIds);
    }

    /**
     * 删除使用订单信息
     *
     * @param orderId 使用订单主键  
     * @return 结果
     */
    @Override
    public int deleteUsingOrderByOrderId(String orderId)
    {
        return usingOrderMapper.deleteById(orderId);
    }

    @Override
    public ManagerTotalDataVO getManageTotalData(QueryUsingCarVo pileVo) {

        Long userId = SecurityUtils.getUserId();
        // 非管理员或未选择用户 则查询当前用户数据
        if (!SysUser.isAdmin(userId) && pileVo.getUserId()==null)
        {
            pileVo.setUserId(userId);
        }
        ManagerTotalDataVO vo = usingOrderMapper.getManageTotalData(pileVo);

        vo.setSumSales(vo.getSumSales().setScale(2, RoundingMode.HALF_UP));
        vo.setReSales(vo.getReSales().setScale(2, RoundingMode.HALF_UP));

        vo.setRealSales(vo.getSumSales().subtract(vo.getReSales()).setScale(2,RoundingMode.HALF_UP));

        vo.setUseFee(vo.getUseFee().setScale(2, RoundingMode.HALF_UP));
        vo.setServiceFee(vo.getServiceFee().setScale(2, RoundingMode.HALF_UP));

        vo.setTotalDistance(vo.getTotalDistance().setScale(2,RoundingMode.HALF_UP));
        vo.setUseTimes(vo.getSumCount());


        Integer realHourValue = Integer.valueOf(vo.getRealHour());
        String lastTotalHour  =    realHourValue / 60 + "小时" + realHourValue % 60 + "分钟";

        vo.setRealHour(lastTotalHour);

        return vo;
    }

    @Override
    public UsingOrder startUseOrder(String carId, String box, Long userId, BigDecimal amount, Integer hour) {
        UsingCar usingCar = usingCarMapper.selectById(carId);
        Assert.notNull(usingCar,"小车未录入");
        UsingPort usingPort = usingPortMapper.selectPort(carId, box);
        Assert.notNull(usingPort,"盒子信息不存在");
        if (null==userId){
            userId = SecurityUtils.getUserId();
        }
        UsingOrder usingOrder = new UsingOrder();
        String orderNumber = RandomUtil.getRandomNumber(32);
        usingOrder.setOrderId(orderNumber);

        usingOrder.setUserId(userId);
        usingOrder.setOrderNumber(orderNumber);
        usingOrder.setOrderState(OrderState.PLACE);
        usingOrder.setVehicleId(carId);
        usingOrder.setPortId(usingPort.getPortId());
        usingOrder.setIsFee(FeeConstant.FREE_FEE);
        usingOrder.setHour(String.valueOf(hour));
        usingOrder.setTenantId(usingPort.getTenantId());
        usingOrderMapper.insert(usingOrder);
        OrderLog orderLog = new OrderLog();
        orderLog.setOrderNumber(orderNumber);
        orderLog.setMainProcess(1L);
        orderLog.setBriefInfo("客户下单");
        orderLog.setLogContent("用户下单");
        orderLog.setTenantId(usingPort.getTenantId());
        orderLog.setCreateTime(new Date());
        orderLogMapper.insertOrderLog(orderLog);
        
        //启动模拟器使用
        usingOrder.setDeviceId(usingPort.getPortId().toString());
        R<String> stringR = simulatorService.startUse(usingOrder);
        log.info("模拟器启动结果:{}", JSONObject.toJSONString(stringR));
        return usingOrder;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void stopUsingOrder(String carId, String box) {
        UsingPort usingPort = usingPortMapper.selectPort(carId, box);
        Assert.notNull(usingPort,"盒子信息为空");
        UsingOrder  order = usingOrderMapper.findUsingOrder(carId,usingPort.getPortId(),UseStatus.USING);
        Assert.notNull(order,"订单信息未找到");
        usingOrderMapper.updateById(order);
        OrderLog orderLog = new OrderLog();
        orderLog.setOrderNumber(order.getOrderNumber());
        orderLog.setMainProcess(1L);
        orderLog.setBriefInfo("客户结束使用");
        orderLog.setLogContent("用户手动结束使用,结算中");
        orderLog.setTenantId(usingPort.getTenantId());
        orderLog.setCreateTime(new Date());
        orderLogMapper.insertOrderLog(orderLog);
        R<String> stringR = simulatorService.stopUse(carId, box);
        log.info("模拟器停止使用结果:{}", JSONObject.toJSONString(stringR));
    }

    @Override
    public void handleOrderInfo(String orderId, Double usingDistance, BigDecimal totalAmount, BigDecimal useFee, BigDecimal serviceFee, String startTime, String endTime, String stopReason) {
        UsingOrder order = usingOrderMapper.selectById(orderId);
        Assert.notNull(order,"订单信息为空");
        order.setUseFee(useFee);
        order.setOrdergold(String.valueOf(totalAmount));
        order.setServiceFee(serviceFee);
        order.setUsingDistance(usingDistance);
        order.setRealEndTime(DateUtil.parseDateTime(endTime));
        long realHour = DateUtil.between(DateUtil.parseDateTime(startTime), DateUtil.parseDateTime(endTime), DateUnit.HOUR);
        order.setRealHour(String.valueOf(realHour));
        order.setOrderState(OrderState.PAYED);
        order.setUseStatus(UseStatus.FINISH_USE);
        order.setPayTime(new Date());
        usingOrderMapper.updateById(order);
        OrderLog orderLog = new OrderLog();
        orderLog.setOrderNumber(order.getOrderNumber());
        orderLog.setMainProcess(1L);
        orderLog.setBriefInfo("完成订单");
        orderLog.setLogContent("已完成订单,消费金额:"+totalAmount);
        orderLog.setTenantId(order.getTenantId());
        orderLog.setCreateTime(new Date());
        orderLogMapper.insertOrderLog(orderLog);
    }

    @Override
    public void updateOrderStart(String orderId, String carId, String box, String startResult, String failReason) {
        UsingOrder order = usingOrderMapper.selectById(orderId);
        Assert.notNull(order,"订单信息为空");
        order.setUseStatus(UseStatus.USING);
        usingOrderMapper.updateById(order);
        OrderLog orderLog = new OrderLog();
        orderLog.setOrderNumber(order.getOrderNumber());
        orderLog.setMainProcess(1L);
        orderLog.setCreateTime(new Date());
        orderLog.setBriefInfo("开始使用");
        orderLog.setLogContent("远程启动，启动结果:"+startResult+",失败原因:"+failReason);
        orderLog.setTenantId(order.getTenantId());
        orderLogMapper.insertOrderLog(orderLog);
    }

    @Override
    public void updateOrderStop(String carId, String box, String stopResult, String failReason) {
        UsingPort usingPort = usingPortMapper.selectPort(carId, box);
        Assert.notNull(usingPort,"盒子信息为空");
        UsingOrder  order = usingOrderMapper.findUsingOrder(carId,usingPort.getPortId(),UseStatus.USING);
        Assert.notNull(order,"使用中订单信息未找到");
        order.setEndTime(LocalDateTimeUtil.format(LocalDateTime.now(),"yyyy-MM-dd HH:mm:ss"));
        order.setOrderState(OrderState.SETTLE);
        usingOrderMapper.updateById(order);
        OrderLog orderLog = new OrderLog();
        orderLog.setOrderNumber(order.getOrderNumber());
        orderLog.setMainProcess(1L);
        orderLog.setCreateTime(new Date());
        orderLog.setBriefInfo("使用结束");
        orderLog.setLogContent("远程使用结束，关闭结果:"+stopResult+",失败原因:"+failReason);
        orderLog.setTenantId(order.getTenantId());
        orderLogMapper.insertOrderLog(orderLog);
    }

    @Override
    public void handleUsingHeartBeat(String orderId, String soc, Double usingDistance, BigDecimal usePrice) {
        log.info("收到实时使用数据:订单号:{},soc:{},已走路程:{},已用金额:{}",orderId,soc,usingDistance,usePrice);
        UsingOrder order = usingOrderMapper.selectById(orderId);
        Assert.notNull(order,"订单信息为空");
        order.setUseStatus(UseStatus.USING);
        order.setOrdergold(String.valueOf(usePrice));
        order.setUsingDistance(usingDistance);
        
        long diffInMillis = DateUtil.between(DateUtil.parseDateTime(order.getStartTime()), new Date(), DateUnit.MS);
        double diffInHours = diffInMillis / 3600000.0;
        DecimalFormat df = new DecimalFormat("0.00");
        String formattedHours = df.format(diffInHours);
        order.setRealHour(formattedHours);
        
        usingOrderMapper.updateById(order);
        MessageDto messageDto  = MessageDto.builder().hasUsingDistance(BigDecimal.valueOf(usingDistance))
                .totalFee(usePrice).useMin((int) DateUtil.between(DateUtil.parseDateTime(order.getStartTime()),new Date(),DateUnit.MINUTE)).preEndMin(12).soc(Integer.valueOf(soc)).build();
        WebSocket.sendMessageToOrder(orderId, JSONUtil.toJsonStr(messageDto));
    }

    @Override
    public Page<UsingOrder> queryOrderList(UsingOrder usingOrder) {
        Page mpPage =new Page(usingOrder.getPageNo(),usingOrder.getPageSize());
        return usingOrderMapper.selectUsingOrderListPage(mpPage,usingOrder);
    }
}
