package com.hcp.simulator.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hcp.simulator.mapper.UsingCarMapper;
import com.hcp.simulator.service.UsingCarService;
import com.hcp.system.api.domain.UsingCar;
import org.springframework.stereotype.Service;

/**
* @author feng
* @description 针对表【c_using_pile(使用车辆表)】的数据库操作Service实现
* @createDate 2024-08-10 16:17:56
*/
@Service
public class UsingCarServiceImpl extends ServiceImpl<UsingCarMapper, UsingCar> implements UsingCarService {

    @Override
    public void updateRunningStatus(String carId, long status) {
        UsingCar car = new UsingCar();
        car.setCarId(carId);
        car.setRunningStatus(status);
        this.updateById(car);
    }
}
