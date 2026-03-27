package com.hcp.mp.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.exception.ServiceException;
import com.hcp.common.security.utils.SecurityUtils;
import com.hcp.system.api.RemoteChargeOrderService;
import com.hcp.system.api.RemoteChargePortService;
import com.hcp.system.api.RemoteUsingService;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.system.api.domain.OrderLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
@Slf4j
public class OrderController {

    @Resource
    private RemoteUsingService remoteUsingService;

    @Resource
    private RemoteUsePortService remoteUsePortService;

    @Resource
    private RemoteUseOrderService remoteUseOrderService;


    @GetMapping("/recent")
    public R<Map<String, Object>> recent(@RequestParam("userId") Long userId) {
        UsingOrder query = new UsingOrder();
        query.setUserId(userId);
        query.setPageNo(1);
        query.setPageSize(1);
        // Assuming the service sorts by create_time desc by default or we can set it
        // query.getParams().put("orderBy", "create_time desc"); // If supported
        
        R<Page<UsingOrder>> result = remoteUseOrderService.queryOrderList(query);
        
        if (result != null && result.getData() != null && !result.getData().getRecords().isEmpty()) {
            UsingOrder order = result.getData().getRecords().get(0);
            Map<String, Object> data = new HashMap<>();
            data.put("orderId", order.getOrderId()); // Use ID or OrderNumber
            data.put("status", "1".equals(order.getOrderState()) ? 1 : 2); // 1: In Progress, 2: Completed
            data.put("statusText", "1".equals(order.getOrderState()) ? "用车中" : "已完成");
            data.put("startTime", order.getStartTime());
            data.put("duration", order.getRealHour() + "分钟"); // Assuming duration is in minutes or calculate it
            data.put("currentCost", order.getOrdergold());
            data.put("vehicleNo", "L" + order.getPileId()); // Assuming PileID represents Vehicle ID
            return R.ok(data);
        }
        
        return R.ok(null); // No recent order
    }


    @GetMapping("/saveOrder")
    public R<UsingOrder> saveOrder(
            @RequestParam(value = "orderType", required = false) String orderType,
            @RequestParam("portId") Long portId,
            @RequestParam("amount") BigDecimal amount,
            @RequestParam("hour") Integer hour,
            @RequestParam("userId") Long userId
    ) {

//        Long userId = SecurityUtils.getUserId();
        R<UsingPort> chargingPortR = remoteUsePortService.getUsePortByPortId(portId);
        if (ObjectUtil.isEmpty(chargingPortR) || ObjectUtil.isEmpty(chargingPortR.getData())) {
            throw new ServiceException("端口查询失败!");
        }
        UsingPort chargingPort = chargingPortR.getData();

        UsingOrder order = remoteUseOrderService.startUse(chargingPort.getPileId(), chargingPort.getDeviceId(), userId, amount, hour).getData();

        return R.ok(order);

    }

    @GetMapping("/queryOrderList")
    public R<Page<UsingOrder>> queryOrderList(@RequestParam(value = "orderStatus", required = false) String orderStatus,
                                             @RequestParam(value = "pageNo") Integer pageNo,
                                             @RequestParam(value = "pageSize") Integer pageSize,
                                             @RequestParam("userId") Long userId) {
//        Long userId = SecurityUtils.getUserId();
        UsingOrder chargingOrder = new UsingOrder();
        chargingOrder.setOrderState(orderStatus);
        chargingOrder.setUserId(userId);
        chargingOrder.setPageNo(pageNo);
        chargingOrder.setPageSize(pageSize);
        R<Page<UsingOrder>> orderList = remoteUseOrderService.queryOrderList(chargingOrder);
        return orderList;
    }

    @GetMapping("/orderDetail")
    public R<UsingOrder> orderDetail(
            @RequestParam("orderNumber") String orderNumber) {
        UsingOrder chargingOrder = remoteUseOrderService.getOrderByOrderNumber(orderNumber).getData();
        return R.ok(chargingOrder);
    }

    @GetMapping("/orderTrace")
    public R<List<OrderLog>> orderTrace(
                                        @RequestParam("orderNumber") String orderNumber) {

        List<OrderLog> orderLogs = remoteUseOrderService.queryOrderLogByOrderNumber(orderNumber).getData();
        return R.ok(orderLogs);
    }

    @GetMapping("/endUse")
    public R<String> endUse(@RequestParam("carId") String carId,
                               @RequestParam("box") String box,
                               @RequestParam(value = "orderNumber", required = false) String orderNumber) {

        R<UsingPort> chargePortByPortId = remoteUsePortService.getUsePortByCarId(Long.valueOf(carId));
        if (ObjectUtil.isEmpty(chargePortByPortId)) {
            return R.fail("使用端口信息未找到");
        }
        String deviceId = chargePortByPortId.getData().getDeviceId();
        String data = remoteUseOrderService.stopUse(orderNumber).getData();
        return R.ok();
    }

}
