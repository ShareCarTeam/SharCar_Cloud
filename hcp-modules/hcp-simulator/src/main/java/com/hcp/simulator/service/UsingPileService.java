package com.hcp.simulator.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hcp.system.api.domain.UsingPile;

/**
* @author feng
* @description 针对表【c_using_pile(使用车辆表)】的数据库操作Service
* @createDate 2024-08-10 16:17:56
*/
public interface UsingPileService extends IService<UsingPile> {

    void updateRunningStatus(String carId, long status);

}
