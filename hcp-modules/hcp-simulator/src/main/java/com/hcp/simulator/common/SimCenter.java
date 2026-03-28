package com.hcp.simulator.common;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.hcp.common.core.exception.base.BaseException;
import com.hcp.simulator.dto.UsingOrderDTO;
import com.hcp.simulator.service.UsingOrderService;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingCar;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.simulator.service.UsingCarService;
import com.hcp.simulator.service.UsingPortService;
import com.hcp.simulator.simulation.SimCarClientImpl;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Log4j2
@Configuration
public class SimCenter {

    private static final Map<String, SimCarClientImpl> carMap = new ConcurrentHashMap<>();

    @Autowired
    private UsingCarService usingCarService;
    @Autowired
    private UsingPortService usingPortService;
    @Autowired
    private UsingOrderService usingOrderService;

    public Boolean isOnline(String carId) {
        return carMap.containsKey(carId);
    }

    public void start(String carId) throws BaseException {
        log.info("启动模拟车辆：{}", carId);
        if (carMap.containsKey(carId)) {
            throw new BaseException("模拟车辆已启动");
        }
        UsingCar usingCar = usingCarService.getById(carId);
        if(usingCar == null){
            throw new BaseException("未查询到车辆信息");
        }
        List<UsingPort> usingPorts = usingPortService.list(); // Simplified, should filter by carId if needed
        if(CollectionUtil.isEmpty(usingPorts)){
            throw new BaseException("未查询到盒子信息");
        }
        SimCarClientImpl carClient = new SimCarClientImpl(usingCar, usingPorts);
        carMap.put(carId, carClient);
        try {
            carClient.start();
            log.info("模拟车辆服务------启动成功");
            usingCarService.updateRunningStatus(carId, 0L);
            for (UsingPort usingPort : usingPorts) {
                usingPort.setState("N");
                usingPort.setGunStatus(0L);
                usingPort.setCanUse(0L);
            }
            usingPortService.updateBatchById(usingPorts);
            usingOrderService.updateNoEndOrder(carId);
        } catch (BaseException ex) {
            throw ex;
        } catch (Exception ex) {
            log.error("启动模拟车辆失败", ex);
            throw new BaseException("未知错误");
        }
    }

    public void stop(String carId) throws BaseException {
        if (!carMap.containsKey(carId)) {
            throw new BaseException("模拟车辆未启动");
        }
        try {
            SimCarClientImpl carClient = carMap.get(carId);
            carClient.stop();
            usingCarService.updateRunningStatus(carId, 1L);
        } finally {
            carMap.remove(carId);
        }
    }

    public void link(String carId, String deviceId) throws BaseException {
        if (!carMap.containsKey(carId)) {
            throw new BaseException("模拟车辆未启动");
        }
        SimCarClientImpl carClient = carMap.get(carId);
        if (!carClient.portIsExist(deviceId)) {
            throw new BaseException("盒子不存在");
        }
        if(carClient.portIsRunning(deviceId)){
            throw new BaseException("车辆正在使用中");
        }
        carClient.link(deviceId);
    }

    public void unlink(String carId, String deviceId) throws BaseException {
        if (!carMap.containsKey(carId)) {
            throw new BaseException("模拟车辆未启动");
        }
        SimCarClientImpl carClient = carMap.get(carId);
        if (!carClient.portIsExist(deviceId)) {
            throw new BaseException("盒子不存在");
        }
        carClient.unLink(deviceId);
    }

    public void startUse(UsingOrderDTO usingOrder) throws BaseException {
        if (!carMap.containsKey(usingOrder.getCarId())) {
            throw new BaseException("模拟车辆未启动");
        }
        SimCarClientImpl carClient = carMap.get(usingOrder.getCarId());
        if (!carClient.portIsExist(usingOrder.getDeviceId())) {
            throw new BaseException("盒子不存在");
        }
        carClient.startUse(usingOrder);
    }

    public void stopUse(String carId, String deviceId) throws BaseException {
        if (!carMap.containsKey(carId)) {
            throw new BaseException("模拟车辆未启动");
        }
        SimCarClientImpl carClient = carMap.get(carId);
        if (!carClient.portIsExist(deviceId)) {
            throw new BaseException("盒子不存在");
        }
        carClient.stopUse(deviceId);
    }

    public void updateNoEndOrder(UsingOrder usingOrder) {
        if (carMap.containsKey(usingOrder.getCarId())) {
            SimCarClientImpl carClient = carMap.get(usingOrder.getCarId());
            carClient.updateNoEndOrder(usingOrder);
        }
    }

    public void handleOrderInfo(UsingOrder usingOrder) {
        if (carMap.containsKey(usingOrder.getCarId())) {
            SimCarClientImpl carClient = carMap.get(usingOrder.getCarId());
            UsingCar car =  usingCarService.getById(usingOrder.getCarId());
            carClient.handleOrderInfo(usingOrder,car);
        }
    }
}
