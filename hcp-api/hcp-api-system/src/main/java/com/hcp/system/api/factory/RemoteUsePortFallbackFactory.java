package com.hcp.system.api.factory;

import com.hcp.common.core.domain.R;
import com.hcp.system.api.RemoteUsePortService;
import com.hcp.system.api.domain.UsePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * 用户服务降级处理
 *
 * @author vctgo
 */
@Component
public class RemoteUsePortFallbackFactory implements FallbackFactory<RemoteUsePortService>
{
    private static final Logger log = LoggerFactory.getLogger(RemoteUsePortFallbackFactory.class);

    @Override
    public RemoteUsePortService create(Throwable throwable)
    {
        log.error("用户服务调用失败:{}", throwable.getMessage());
        return new RemoteUsePortService()
        {
            @Override
            public R<UsePort> getPortByPortId(Long portId) {
                return R.fail("获取端口信息是失败:" + throwable.getMessage());
            }

        };
    }
}
