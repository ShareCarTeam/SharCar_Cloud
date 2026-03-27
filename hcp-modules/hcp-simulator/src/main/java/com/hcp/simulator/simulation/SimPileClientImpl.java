package com.hcp.simulator.simulation;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.hcp.common.core.exception.base.BaseException;
import com.hcp.simulator.dto.UsingOrderDTO;
import com.hcp.system.api.RemoteUsingService;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.simulator.dto.UsingInfoDTO;
import com.hcp.simulator.service.ChargingOrderService;
import com.hcp.simulator.simulation.interfaces.SimPileIClient;
import lombok.Data;
import lombok.extern.log4j.Log4j2;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Log4j2
@Data
public class SimPileClientImpl implements SimPileIClient {

    private String connectorId;

    /**
     * 端口对应的盒子信息
     */
    Map<String, UsingPort> portMap;

    /**
     * 端口对应的使用信息
     */
    Map<String, UsingInfoDTO> usingInfoMap = new ConcurrentHashMap<>();

    /**
     * 端口对应的订单信息
     */
    Map<String, UsingOrderDTO> usingOrderMap = new ConcurrentHashMap<>();

    /**
     * 车辆信息
     */
    private UsingPile usingPile;

    long lastRealtime = 0;
    Map<String, UsingOrderDTO> usingOrderItemMap;
    private ChargingOrderService chargingOrderService;
    private RemoteUsingService remoteUsingService;


    public SimPileClientImpl(UsingPile usingPile, List<UsingPort> usingPorts) {
        usingOrderItemMap = new ConcurrentHashMap<>();
        this.usingPile = usingPile;
        this.portMap = usingPorts.stream().collect(Collectors.toConcurrentMap(UsingPort::getQrCode, usingPort -> usingPort));
        this.chargingOrderService = SpringUtil.getBean(ChargingOrderService.class);
        this.remoteUsingService = SpringUtil.getBean(RemoteUsingService.class);
    }

    @Override
    public void start() throws BaseException {
        synchronized (this) {
            for (UsingPort usingPort : portMap.values()) {
                usingPort.setState("N");
                usingPort.setGunStatus(0L);
                log.info("车辆：{},{}初始化成功!", usingPile.getName(), usingPort.getName());
            }
            this.usingPile.setRunningStatus(0L);
        }
        this.startHeart();
    }

    @Override
    public void stop() throws BaseException {
        synchronized (this) {
            usingPile.setRunningStatus(1L);
        }
        //关闭未结束的订单
        for (UsingOrderDTO usingOrder : usingOrderMap.values()) {
            sendTradeInfo(usingOrder.getDeviceId(), "车辆离线,停止使用订单");
        }
        for (UsingPort usingPort : portMap.values()) {
            usingPort.setState("N");
        }
        log.info("【模拟车辆{}】下线", usingPile.getCarId());
    }

    @Override
    public Long link(String deviceId) throws BaseException {
        UsingPort usingPort = portMap.get(deviceId);
        UsingOrderDTO usingOrderDTO = usingOrderMap.get(deviceId);
        if (usingOrderDTO != null) {
            if (usingPort.getGunStatus() == 1) {
                log.info("=====》使用中无法插枪{}-{}", usingPile.getCarId(), usingPort.getGunStatus());
                return usingPort.getGunStatus();
            }
        }
        try {
            remoteUsingService.ControlInsert(usingPile.getCarId(), deviceId, "1");
        } catch (Exception e) {
            log.error("远程调用更新插枪状态接口失败:{}", e.getMessage());
        }
        log.info("=====》插枪");
        if (usingOrderDTO != null) {
            //已有订单，更新为使用中
            usingPort.setGunStatus(1L);
        }else {
            //没有订单，更新为正在启动使用
            usingPort.setGunStatus(3L);
        }
        startSendRealTime(deviceId);
        return usingPort.getGunStatus();
    }

    @Override
    public Long unlink(String deviceId) throws BaseException {
        UsingPort usingPort = portMap.get(deviceId);
        if (usingPort.getGunStatus() == 1) {
            log.info("=====》使用中无法拔枪");
            return usingPort.getGunStatus();
        }
        try {
            remoteUsingService.ControlInsert(usingPile.getCarId(), deviceId, "0");
        } catch (Exception e) {
            log.error("远程调用更新拔枪状态接口失败:{}", e.getMessage());
        }
        log.info("=====》拔枪");
        usingPort.setState("N");
        usingPort.setGunStatus(0L);
        sendRealTimeData(true, deviceId);
        return usingPort.getGunStatus();
    }

    @Override
    public Long startUse(UsingOrderDTO usingOrder) throws BaseException {
        UsingPort usingPort;
        synchronized (this) {
            usingPort = portMap.get(usingOrder.getDeviceId());
            log.info("车辆{}状态码：{}", usingPile.getCarId(), usingPile.getRunningStatus());
            usingOrderItemMap = new HashMap<>();
            if(usingPort.getGunStatus() == 0){
                //没有插枪，更新为正在启动使用
                usingPort.setGunStatus(3L);
            }else if(usingPort.getGunStatus() == 3){
                //已插枪，更新为正在启动使用
                usingPort.setGunStatus(1L);
            } else {
                log.warn("【使用订单-使用失败】订单号：{}，车辆编号：{}，端口号：{}",usingOrder.getOrderId(),usingPort.getCarId() ,usingPort.getQrCode());
                throw new BaseException("正在使用中");
            }
        }
        log.info("【使用订单-开始使用】订单号：{}，车辆编号：{},端口号：{}", usingOrder.getOrderId(), this.usingPile.getCarId(), usingOrder.getDeviceId());
        this.usingOrderMap.put(usingOrder.getDeviceId(), usingOrder);
        startSendRealTime(usingOrder.getDeviceId());
        return usingPort.getGunStatus();
    }

    @Override
    public Long stopUse(String deviceId) throws BaseException {
        UsingOrderDTO usingOrder = this.usingOrderMap.get(deviceId);
        if (usingOrder == null) {
            log.info("【手动停止使用】车辆编号：,端口号：" + this.usingPile.getCarId(), deviceId);
            //端口不存在订单直接停止
            this.portMap.get(deviceId).setState("N");
            this.portMap.get(deviceId).setGunStatus(0L);
            return 0L;
        }
        log.info("【手动停止使用】车辆编号：{},端口号：{},订单号：{}", this.usingPile.getCarId(), deviceId, usingOrder.getOrderId());
        UsingPort usingPort = portMap.get(usingOrder.getDeviceId());
        if (usingPort.getGunStatus() == 1) {
            usingPort.setState("N");
            usingPort.setGunStatus(0L);
            sendRealTimeData(true, deviceId);
        } else {
            throw new BaseException("【手动停止使用-停止失败】车辆编号：" + this.usingPile.getCarId() + "端口号：" + deviceId + "订单号" + usingOrder.getOrderId());
        }
        log.info("【手动停止使用-发送停机回复】车辆编号：{}", usingPile.getCarId());
        sendTradeInfo(deviceId, "手动停止使用订单");
        return usingPort.getGunStatus();
    }

    @Override
    public void sendRealTimeData(Boolean sendForce, String deviceId) throws BaseException {
        try {
            UsingOrderDTO usingOrder = usingOrderMap.get(deviceId);
            long minDurant = (usingOrder == null) ? 60000 : 15000;
            if ((System.currentTimeMillis() - lastRealtime < minDurant) && !sendForce) {
                return;
            }
            lastRealtime = System.currentTimeMillis();
            UsingPort usingPort = portMap.get(deviceId);
            UsingInfoDTO usingInfoDTO = usingInfoMap.get(usingPort.getQrCode());
            if (usingInfoDTO == null || usingOrder == null || usingPort.getGunStatus() == 0 || usingPort.getGunStatus() == 3) {
                usingInfoDTO = new UsingInfoDTO(usingPile.getCarId(), usingPort.getQrCode(), usingPort.getGunStatus(), 0F, 0D, BigDecimal.ZERO, BigDecimal.ZERO, new Date(), new Date());
                usingInfoMap.put(usingPort.getQrCode(), usingInfoDTO);
            } else {
                usingInfoDTO.setGunStatus(usingPort.getGunStatus());
                usingInfoDTO.setSoc(usingInfoDTO.getSoc() + Math.round(RandomUtil.randomFloat(0.1F, 1F) * 10) / 10.0F);
                usingInfoDTO.setUsingDistance(usingInfoDTO.getUsingDistance() + Math.round(RandomUtil.randomFloat(0.1F, 0.8F) * 10) / 10.0F);
                usingInfoDTO.setUsePrice(BigDecimal.valueOf(usingInfoDTO.getUsingDistance() * 1.5F));
                usingInfoDTO.setServiceFee(usingInfoDTO.getServiceFee().add(BigDecimal.valueOf(0.1F)));
                usingInfoDTO.setEndTime(new Date());
                try {
                    remoteUsingService.usingHeartBeat(usingPile.getCarId(), usingPort.getQrCode(), usingOrder.getOrderId(), String.valueOf(usingInfoDTO.getGunStatus()),
                            String.valueOf(NumberUtil.parseInt(String.valueOf(usingInfoDTO.getSoc()))), usingInfoDTO.getUsingDistance(),
                            usingInfoDTO.getUsePrice());
                } catch (Exception e) {
                    log.error("远程调用使用中心跳接口失败", e);
                }
            }
            if (usingInfoDTO.getSoc() >= 100) {
                if (usingOrder != null) {
                    log.info("订单{}：车辆{}({}),里程达标自动停止", usingOrder.getOrderId(),usingPile.getCarId(), deviceId);
                }
                usingInfoDTO.setSoc(100F);
                sendTradeInfo(deviceId, "里程达标自动停止");
            }
        } catch (Exception e) {
            log.error("{}车辆({}),{}({}),发送实时状态数据失败:{}", usingPile.getName(),usingPile.getCarId(),portMap.get(deviceId).getName(),deviceId,e.getMessage());
        }
    }

    @Override
    public void sendTradeInfo(String deviceId, String stopReason) throws BaseException {
        try {
            UsingOrderDTO usingOrder = usingOrderMap.get(deviceId);
            //使用完成后，更新使用订单信息，发送使用数据
            if (usingOrder == null) {
                log.error("车辆{}，端口号{}，使用订单不存在!", this.usingPile.getCarId(), deviceId);
                return;
            }
            UsingInfoDTO usingInfoDTO = usingInfoMap.get(usingOrder.getDeviceId());
            usingInfoDTO.setEndTime(new Date());
            try {
                remoteUsingService.orderInfo(usingOrder.getOrderId(), Double.valueOf(usingInfoDTO.getUsingDistance()),
                        DateUtil.formatDateTime(usingInfoDTO.getStartTime()), DateUtil.formatDateTime(usingInfoDTO.getEndTime()),
                        usingInfoDTO.getUsePrice(), usingInfoDTO.getServiceFee(), usingInfoDTO.getUsePrice().add(usingInfoDTO.getServiceFee()), stopReason);
            }catch (Exception e){
                log.error("远程调用发送使用订单信息接口失败:{}", e.getMessage());
            }
        } catch (Exception e) {
            log.error("车辆{}：端口{},发送使用订单信息失败", usingPile.getCarId(), deviceId, e);
            throw new RuntimeException("发送使用订单信息失败");
        } finally {
            usingInfoMap.remove(deviceId);
            usingOrderMap.remove(deviceId);
            UsingPort usingPort = portMap.get(deviceId);
            if (usingPort != null) {
                usingPort.setState("N");
                usingPort.setGunStatus(0L);
            }
        }
    }

    public synchronized void startSendRealTime(String deviceId) throws BaseException {
        String state = portMap.get(deviceId).getState();
        if("N".equals(state)){
            portMap.get(deviceId).setState("Y");
            new Thread(() -> {
                for (; ; ) {
                    try {
                        if (deviceId == null) {
                            break;
                        }
                        UsingPort usingPort = portMap.get(deviceId);
                        if(usingPort == null){
                            log.warn("车辆{}不存在端口{},无法发送心跳",usingPile.getCarId(),deviceId);
                            break;
                        }
                        log.info("循环-端口实时状态数据心跳----{}", deviceId);
                        //充端口实时状态数据给服务器
                        sendRealTimeData(true,deviceId);
                        Thread.sleep(5000);
                        if("N".equals(usingPort.getState()) || usingPort.getGunStatus() == 0L){
                            log.info("车辆{}端口{}已断开,停止发送心跳",usingPile.getCarId(),deviceId);
                            break;
                        }
                    } catch (Exception e) {
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException ex) {
                            throw new RuntimeException(ex);
                        }
                        log.error("{}车辆({}),发送心跳失败:{}", usingPile.getName(),usingPile.getCarId(),e.getMessage());
//                    throw new RuntimeException("端口发送心跳失败");
                    }
                }
            }).start();
        }
    }

    @Override
    public void startHeart() throws BaseException {
        new Thread(() -> {
            for (; ; ) {
                try {
                    //发送一般心跳
                    if (usingPile == null) {
                        break;
                    }
                    log.info("循环-车辆心跳----{}", usingPile.getCarId());
                    try {
                        //车辆发送心跳给服务器
                        remoteUsingService.saveHeartBeat(usingPile.getCarId());
                    } catch (Exception e) {
                        log.error("远程调用发送车辆心跳失败:{}", e.getMessage());
                    }
                    Thread.sleep(10000);
                    if (usingPile != null && usingPile.getRunningStatus() == 1) {
                        log.info("车辆{}已断开，停止发送心跳",usingPile.getCarId());
                        break;
                    }
                } catch (Exception e) {
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                    log.error("{}车辆({}),发送心跳失败:{}", usingPile.getName(),usingPile.getCarId(),e.getMessage());
//                    throw new RuntimeException("车辆发送心跳失败");
                }
            }
        }).start();
    }

    public boolean portIsExist(String deviceId){
        return portMap.get(deviceId) != null;
    }

    public boolean portIsUse(String deviceId){
        return "Y".equals(portMap.get(deviceId).getState());
    }

    @Override
    public boolean portIsRunning(String deviceId) {
        return portMap.get(deviceId).getGunStatus() == 1;
    }

    public boolean portIsCharging(String deviceId){
        return portMap.get(deviceId).getGunStatus() == 1;
    }

    public Long getPortIdByDeviceId(String deviceId){
        return portMap.get(deviceId).getPortId();
    }
}
