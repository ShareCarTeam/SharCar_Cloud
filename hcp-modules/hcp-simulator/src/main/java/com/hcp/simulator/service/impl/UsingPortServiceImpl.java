package com.hcp.simulator.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hcp.simulator.mapper.UsingPortMapper;
import com.hcp.simulator.service.UsingPortService;
import com.hcp.system.api.domain.UsingPort;
import org.springframework.stereotype.Service;

/**
* @author feng
* @description 针对表【c_using_port(车辆端口表)】的数据库操作Service实现
* @createDate 2024-08-10 16:36:46
*/
@Service
public class UsingPortServiceImpl extends ServiceImpl<UsingPortMapper, UsingPort> implements UsingPortService {

}
