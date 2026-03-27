package com.hcp.simulator.simulation.interfaces;


import com.hcp.common.core.exception.base.BaseException;
import com.hcp.simulator.dto.UsingOrderDTO;

public interface SimPileIClient {

    /**
     * 车辆启动
     */
    void start() throws BaseException;

    /**
     * 车辆停止
     */
    void stop() throws BaseException;

    /**
     * 插枪（归还/放入遥控）
     */
    Long link(String deviceId) throws BaseException;

    /**
     * 拔枪（使用/取出遥控）
     */
    Long unlink(String deviceId) throws BaseException;

    /**
     * 开始使用
     */
    Long startUse(UsingOrderDTO usingOrder) throws BaseException;

    /**
     * 停止使用
     */
    Long stopUse(String deviceId) throws BaseException;

    void sendRealTimeData(Boolean sendForce,String deviceId) throws BaseException;

    void sendTradeInfo(String deviceId,String stopReason) throws BaseException;

    void startHeart() throws BaseException;

    /**
     * 判断端口是否存在
     */
    boolean portIsExist(String deviceId);

    /**
     * 判断端口是否正在使用
     */
    boolean portIsUse(String deviceId);

    /**
     * 判断端口是否正在运行
     */
    boolean portIsRunning(String deviceId);

    /**
     * 根据设备ID获取端口Id
     */
    Long getPortIdByDeviceId(String deviceId);

}
