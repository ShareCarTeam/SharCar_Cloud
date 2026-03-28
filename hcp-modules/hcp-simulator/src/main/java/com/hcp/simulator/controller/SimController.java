package com.hcp.simulator.controller;

import com.hcp.common.core.domain.R;
import com.hcp.common.core.exception.base.BaseException;
import com.hcp.simulator.common.SimCenter;
import com.hcp.simulator.dto.UsingOrderDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Log4j2
@RestController
@RequestMapping("/sim/v1")
@Tag(name = "模拟物流车")
public class SimController {

    @Autowired
    private SimCenter simCenter;

    @Operation(summary = "启动模拟车辆")
    @GetMapping("/start")
    public R<String> start(@Parameter(description = "车辆ID") String carId) {
        try {
            log.info("sim-api-start");
            if (StringUtils.isBlank(carId)) {
                return R.fail("车辆编号无效");
            }
            log.info("sim-api-start-check");
            if (simCenter.isOnline(carId)) {
                return R.fail("车辆已启动，请勿重复启动");
            }
            log.info("sim-api-start-run");
            simCenter.start(carId);
        } catch (BaseException ex) {
            log.error("模拟车辆启动失败", ex);
            return R.fail(ex.getDefaultMessage());
        }
        return R.ok("启动成功");
    }

    @Operation(summary = "停止模拟车辆")
    @GetMapping("/stop")
    public R<String> stop(@Parameter(description = "车辆ID") String carId) {
        if (StringUtils.isBlank(carId)) {
            return R.fail("车辆编号无效");
        }
        try {
            simCenter.stop(carId);
            return R.ok("停止成功");
        } catch (BaseException ex) {
            log.error("模拟车辆停止失败", ex);
            return R.fail(ex.getDefaultMessage());
        }
    }

    @Operation(summary = "归还/取出遥控")
    @GetMapping("/link")
    public R<String> link(@Parameter(description = "车辆ID") String carId, @Parameter(description = "盒子-设备ID") String deviceId) {
        if (StringUtils.isBlank(carId) || StringUtils.isBlank(deviceId)) {
            return R.fail("车辆编号或盒子编号无效");
        }
        try {
            simCenter.link(carId, deviceId);
            return R.ok("操作成功");
        } catch (BaseException ex) {
            log.error("模拟车辆操作失败", ex);
            return R.fail(ex.getDefaultMessage());
        }
    }

    @Operation(summary = "取出遥控")
    @GetMapping("/unlink")
    public R<String> unLink(@Parameter(description = "车辆ID") String carId, @Parameter(description = "盒子-设备ID") String deviceId) {
        if (StringUtils.isBlank(carId) || StringUtils.isBlank(deviceId)) {
            return R.fail("车辆编号或盒子编号无效");
        }
        try {
            simCenter.unlink(carId, deviceId);
            return R.ok("操作成功");
        } catch (BaseException ex) {
            log.error("模拟车辆操作失败", ex);
            return R.fail(ex.getDefaultMessage());
        }
    }

    @Operation(summary = "开始使用")
    @PostMapping("/startUse")
    public R<String> startUse(@RequestBody UsingOrderDTO usingOrder) {
        if(usingOrder == null){
            return R.fail("usingOrder无效");
        }
        if (StringUtils.isBlank(usingOrder.getCarId()) || StringUtils.isBlank(usingOrder.getDeviceId())) {
            return R.fail("车辆编号或盒子编号无效");
        }
        try {
            simCenter.startUse(usingOrder);
            return R.ok("开始使用成功");
        } catch (BaseException e) {
            log.error("开始使用失败", e);
            return R.fail(e.getDefaultMessage());
        }
    }

    @Operation(summary = "停止使用")
    @GetMapping("/endUse")
    public R<String> endUse(@Parameter(description = "车辆编号") String carId, @Parameter(description = "设备-盒子ID") String deviceId) {
        if (StringUtils.isBlank(carId) || deviceId == null) {
            return R.fail("车辆编号或盒子编号无效");
        }
        try {
            simCenter.stopUse(carId, deviceId);
            return R.ok("停止使用成功");
        } catch (BaseException ex) {
            log.error("停止使用失败", ex);
            return R.fail(ex.getDefaultMessage());
        }
    }

}
