package com.hcp.system.api;

import com.hcp.common.core.constant.ServiceNameConstants;
import com.hcp.common.core.domain.R;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.factory.RemoteSimulatorFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 模拟器服务
 *
 * @author vctgo
 */
@FeignClient(contextId = "remoteSimulatorService", value = ServiceNameConstants.SIMULATOR_SERVICE, fallbackFactory = RemoteSimulatorFallbackFactory.class)
public interface RemoteSimulatorService
{
    //启动模拟器使用
    @PostMapping(value = "/sim/v1/startUse")
    public R<String> startUse(@RequestBody UsingOrder usingOrder);

    //停止模拟器使用
    @GetMapping(value = "/sim/v1/endUse")
    public R<String> stopUse(@RequestParam("carId") String carId, @RequestParam("deviceId") String deviceId);
}
