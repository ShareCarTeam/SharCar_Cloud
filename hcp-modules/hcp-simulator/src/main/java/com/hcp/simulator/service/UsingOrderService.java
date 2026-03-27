package com.hcp.simulator.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hcp.system.api.domain.UsingOrder;

/**
* @author: fengzhangbin
* @description: 针对表【c_using_order(使用订单表)】的数据库操作Service
* @createDate: 2024-08-09
*/
public interface UsingOrderService extends IService<UsingOrder> {

    void updateNoEndOrder(String carId);

}
