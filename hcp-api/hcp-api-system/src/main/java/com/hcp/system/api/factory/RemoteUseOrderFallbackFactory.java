package com.hcp.system.api.factory;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.system.api.RemoteUseOrderService;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.OrderLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 用户服务降级处理
 *
 * @author vctgo
 */
@Component
@Slf4j
public class RemoteUseOrderFallbackFactory implements FallbackFactory<RemoteUseOrderService>
{

    @Override
    public RemoteUseOrderService create(Throwable throwable)
    {
        log.error("用户服务调用失败:{}", throwable.getMessage());
        return new RemoteUseOrderService()
        {
            @Override
            public R<UsingOrder> getOrderByOrderNumber(String orderNumber) {
                return R.fail("获取订单信息失败:" + throwable.getMessage());
            }

            @Override
            public R<List<OrderLog>> queryOrderLogByOrderNumber( String orderNumber) {
                return R.fail("获取订单日志信息失败:" + throwable.getMessage());
            }

            @Override
            public R<Page<UsingOrder>> queryOrderList(UsingOrder chargingOrder) {
                return R.fail("获取订单列表失败:" + throwable.getMessage());
            }


        };

    }
}
