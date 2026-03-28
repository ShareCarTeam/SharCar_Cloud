package com.hcp.mp.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.exception.ServiceException;
import com.hcp.system.api.RemoteUsingService;
import com.hcp.system.api.RemoteUseOrderService;
import com.hcp.system.api.RemoteUsePortService;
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
        
        R<Page<UsingOrder>> result = remoteUseOrderService.queryOrderList(query);
        
        if (result != null && result.getData() != null && !result.getData().getRecords().isEmpty()) {
            UsingOrder order = result.getData().getRecords().get(0);
            Map<String, Object> data = new HashMap<>();
            data.put("orderId", order.getOrderId());
            data.put("status", "1".equals(order.getOrderState()) ? 1 : 2); // 1: In Progress, 2: Completed
            data.put("statusText", "1".equals(order.getOrderState()) ? "用车中" : "已完成");
            data.put("startTime", order.getStartTime());
            data.put("duration", order.getRealHour() + "分钟");
            data.put("currentCost", order.getOrdergold());
            data.put("vehicleNo", "L" + order.getVehicleId());
            return R.ok(data);
        }
        
        return R.ok(null);
    }


    @GetMapping("/saveOrder")
    public R<UsingOrder> saveOrder(
            @RequestParam(value = "orderType", required = false) String orderType,
            @RequestParam("portId") Long portId,
            @RequestParam("amount") BigDecimal amount,
            @RequestParam("hour") Integer hour,
            @RequestParam("userId") Long userId
    ) {

        R<UsingPort> usingPortR = remoteUsePortService.getUsePortByPortId(portId);
        if (ObjectUtil.isEmpty(usingPortR) || ObjectUtil.isEmpty(usingPortR.getData())) {
            throw new ServiceException("端口查询失败!");
        }
        UsingPort usingPort = usingPortR.getData();

        // startUse is in remoteUsingService
        UsingOrder order = remoteUsingService.startUse(usingPort.getCarId(), usingPort.getQrCode(), userId, amount, hour).getData();

        return R.ok(order);

    }

    @GetMapping("/queryOrderList")
    public R<Page<UsingOrder>> queryOrderList(@RequestParam(value = "orderStatus", required = false) String orderStatus,
                                             @RequestParam(value = "pageNo") Integer pageNo,
                                             @RequestParam(value = "pageSize") Integer pageSize,
                                             @RequestParam("userId") Long userId) {
        UsingOrder usingOrder = new UsingOrder();
        usingOrder.setOrderState(orderStatus);
        usingOrder.setUserId(userId);
        usingOrder.setPageNo(pageNo);
        usingOrder.setPageSize(pageSize);
        return remoteUseOrderService.queryOrderList(usingOrder);
    }

    @GetMapping("/orderDetail")
    public R<UsingOrder> orderDetail(
            @RequestParam("orderNumber") String orderNumber) {
        UsingOrder usingOrder = remoteUseOrderService.getOrderByOrderNumber(orderNumber).getData();
        return R.ok(usingOrder);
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

        // stopUse is in remoteUsingService
        return remoteUsingService.stopUse(carId, box);
    }

}
