package com.hcp.simulator.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hcp.simulator.mapper.UsingOrderMapper;
import com.hcp.simulator.service.UsingOrderService;
import com.hcp.system.api.domain.UsingOrder;
import org.springframework.stereotype.Service;

/**
* @author: fengzhangbin
* @description: 针对表【c_using_order(使用订单表)】的数据库操作Service实现
* @createDate: 2024-08-09
*/
@Service
public class UsingOrderServiceImpl extends ServiceImpl<UsingOrderMapper, UsingOrder> implements UsingOrderService {

    @Override
    public void updateNoEndOrder(String carId) {
        this.lambdaUpdate()
                     .eq(UsingOrder::getVehicleId, carId)
                     .eq(UsingOrder::getUseStatus, "9002")
                     .set(UsingOrder::getUseStatus, "9003")
                     .update();
    }
}
