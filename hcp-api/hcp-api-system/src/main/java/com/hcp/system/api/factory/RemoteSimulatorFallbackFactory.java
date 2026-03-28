package com.hcp.system.api.factory;

import com.hcp.common.core.domain.R;
import com.hcp.system.api.RemoteSimulatorService;
import com.hcp.system.api.domain.UsingOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * 模拟器服务降级处理
 *
 * @author vctgo
 */
@Component
public class RemoteSimulatorFallbackFactory implements FallbackFactory<RemoteSimulatorService>
{
    private static final Logger log = LoggerFactory.getLogger(RemoteSimulatorFallbackFactory.class);

    @Override
    public RemoteSimulatorService create(Throwable throwable)
    {
        log.error("模拟器服务调用失败:{}", throwable.getMessage());
        return new RemoteSimulatorService()
        {

            @Override
            public R<String> startUse(UsingOrder usingOrder) {
                return R.fail("启动模拟器使用失败:" + throwable.getMessage());
            }

            @Override
            public R<String> stopUse(String carId, String deviceId) {
                return R.fail("停止模拟器使用失败:" + throwable.getMessage());
            }
        };
    }
}
