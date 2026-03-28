package com.hcp.simulator.simulation.interfaces;

import com.hcp.common.core.exception.base.BaseException;
import com.hcp.simulator.dto.UsingOrderDTO;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingCar;

public interface SimCarIClient {

    void start() throws BaseException;

    void stop() throws BaseException;

    Long link(String deviceId) throws BaseException;

    Long unlink(String deviceId) throws BaseException;

    Long startUse(UsingOrderDTO usingOrder) throws BaseException;

    Long stopUse(String deviceId) throws BaseException;

    void sendRealTimeData(Boolean sendForce, String deviceId) throws BaseException;

    void sendTradeInfo(String deviceId, String stopReason) throws BaseException;

    void startHeart() throws BaseException;

    boolean portIsRunning(String deviceId);

    default void updateNoEndOrder(UsingOrder usingOrder) {}

    default void handleOrderInfo(UsingOrder usingOrder, UsingCar car) {}
}
