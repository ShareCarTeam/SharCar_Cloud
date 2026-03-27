package com.hcp.system.api;

import com.hcp.common.core.constant.ServiceNameConstants;
import com.hcp.common.core.domain.R;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.system.api.factory.RemoteUsePortFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务
 *
 * @author vctgo
 */ 
@FeignClient(contextId = "RemoteUsePortService", value = ServiceNameConstants.OPERATOR_SERVICE)
public interface RemoteUsePortService
{
    /**
     * 根据小车id查询使用端口信息
     *
     * @param carId 小车Id
     * @return 结果
     */
    @GetMapping("/port/info/{carId}")
    R<UsingPort> getUsePortByCarId(@PathVariable("carId") Long carId);

}
