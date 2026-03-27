package com.hcp.operator.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.operator.service.*;
import com.hcp.system.api.domain.Bo.FeeRangeTime;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.system.api.domain.UsingPort;
import com.hcp.system.api.domain.Heartbeat;
import com.hcp.system.api.domain.vo.UsingPileVO;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/use")
@Slf4j
public class UseController extends BaseController {
    @Autowired
    private IHeartbeatService heartbeatService;
    @Autowired
    private IUsingPileService usingPileService;
    @Autowired
    private ICustomPriceService customPriceService;
    @Autowired
    private IUsingPortService usingPortService;
    @Autowired
    private IUsingOrderService usingOrderService;

    //处理设备心跳
    @GetMapping("/heartBeat")
    R<String> saveHeartBeat(@RequestParam("carId") String carId){
        assert carId != null;
        UsingPile usingPile = usingPileService.getById(carId);
        if(usingPile == null){
            return R.fail("车辆不存在");
        }
        Heartbeat heartbeat = Heartbeat.builder()
                .pileId(carId).chargestate("0").deviceId("").sourcemsg("")
                .build();
        heartbeat.setTenantId(usingPile.getTenantId());
        heartbeatService.updateHeartbeat(heartbeat);
        return R.ok();
    }

    /**
     * 注册设备，查询设备是否在平台上
     *
     * @param carId 车辆Id
     * @return 结果
     */
    @GetMapping("/checkPile")
    R<UsingPile> checkPile(@RequestParam("carId") String carId){
        return R.ok(usingPileService.getById(carId));
    }

    /**
     * 查询计费规则
     *
     * @param carId 车辆Id
     * @return 计费规则
     */
    @GetMapping("/feeInfo")
    R<List<FeeRangeTime>> getFeeInfo(@RequestParam("carId") String carId){
        assert carId != null;
        return R.ok(customPriceService.getPriceByPileId(carId));
    }

    /**
     * 插枪状态更新
     *
     * @param carId 车辆Id
     * @param box   接口号
     * @param ControlInsert   1插枪0拔枪
     * @return 结果
     */
    @GetMapping("/ControlInsert")
    R<String> ControlInsert(@RequestParam("carId") String carId, @RequestParam("box") String box,
                        @RequestParam("ControlInsert") String ControlInsert){
        usingPortService.updateGunStatus(carId, box, ControlInsert);
        return R.ok();
    }

    /**
     * 开始使用
     *
     * @param carId 车辆编号
     * @param box   接口号
     * @param amount 使用金额
     * @return 结果
     */
    @GetMapping("/startUse")
    R<UsingOrder> startUse(@RequestParam("carId") String carId, @RequestParam("box") String box,
                                 @RequestParam("userId")Long userId,@RequestParam("amount") BigDecimal amount,
                                 @RequestParam("hour")Integer hour){
        UsingOrder order = usingOrderService.startUseOrder(carId, box, userId, amount, hour);
        return R.ok(order);
    }

    /**
     * 结束使用
     *
     * @param carId 车辆编号
     * @param box   接口号
     * @return 结果
     */
    @GetMapping("/stopUse")
    R<String> stopUse(@RequestParam("carId") String carId, @RequestParam("box") String box){
        usingOrderService.stopUsingOrder(carId, box);
        return R.ok();
    }

    /**
     * 订单信息
     *
     * @param orderId     订单编号
     * @param usingDistance  已走路程
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param useFee 使用费
     * @param serviceFee  服务费
     * @param totalAmount 总费用
     * @param stopReason  结束原因
     * @return 结果
     */
    @GetMapping("/orderInfo")
    R<String> orderInfo(@RequestParam("orderId") String orderId, @RequestParam("usingDistance") Double usingDistance,
                        @RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime,
                        @RequestParam("useFee") BigDecimal useFee, @RequestParam("serviceFee") BigDecimal serviceFee,
                        @RequestParam("totalAmount") BigDecimal totalAmount, @RequestParam("stopReason") String stopReason){
        usingOrderService.handleOrderInfo(orderId, usingDistance, totalAmount, useFee, serviceFee, startTime, endTime, stopReason);
        return R.ok();
    }

    /**
     * 启动结果
     *
     * @param carId      车辆Id
     * @param box        接口号
     * @param orderId     订单号
     * @param startResult 启动结果
     * @param failReason  失败原因
     * @return 结果
     */
    @GetMapping("/startResult")
    R<String> startResult(@RequestParam("carId") String carId, @RequestParam("box") String box,
                          @RequestParam("orderId") String orderId, @RequestParam("startResult") String startResult,
                          @RequestParam("failReason") String failReason){
        usingOrderService.updateOrderStart(orderId, carId, box, startResult, failReason);
        return R.ok();
    }

    /**
     * 停止使用结果
     *
     * @param carId     车辆Id
     * @param box       接口号
     * @param stopResult 停止结果
     * @param failReason 失败原因
     * @return 停止结果
     */
    @GetMapping("/stopResult")
    R<String> stopResult(@RequestParam("carId") String carId, @RequestParam("box") String box,
                         @RequestParam("stopResult") String stopResult, @RequestParam("failReason") String failReason){
        usingOrderService.updateOrderStop(carId, box, stopResult, failReason);
        return R.ok();
    }

    /**
     * 使用中心跳
     * @param carId 车辆Id
     * @param box 接口号
     * @param orderId 订单号
     * @param status 接口状态
     * @param soc soc
     * @param usingDistance 已走路程
     * @param usePrice 已用金额
     * @return 结果
     */
    @GetMapping("/usingHeartBeat")
    R<String> usingHeartBeat(@RequestParam("carId") String carId, @RequestParam("box") String box,
                                @RequestParam("orderId") String orderId, @RequestParam("status") String status,
                                @RequestParam("soc") String soc, @RequestParam("usingDistance") Double usingDistance,
                                @RequestParam("usePrice") BigDecimal usePrice){
        usingOrderService.handleUsingHeartBeat(orderId, soc, usingDistance, usePrice);
        return R.ok();
    }
    @PostMapping("/getBoxInfo")
    @ApiOperation("查询使用小车列表")
    public R<List<BoxVO>> getBoxInfo(@RequestBody BoxInfoReqVO boxInfoReqVO) {
        List<BoxVO> boxInfo = usingPileService.getBoxInfo(boxInfoReqVO);
        return R.ok(boxInfo);
    }
    @GetMapping("/queryUsingPileData")
    @ApiOperation("查询使用车辆详情")
    public R<UsingPileVO> queryUsingPileData(@RequestParam("carId") String carId) {
        UsingPileVO usingPileVo = usingPileService.queryUsingPileData(carId);
        if (ObjectUtil.isNotEmpty(usingPileVo)){
            List<UsingPort> portData = usingPortService.selectPortByCarId(carId);
            usingPileVo.setList(portData);
        }
        return R.ok(usingPileVo);
    }

    @GetMapping("/boxDetail")
    public R<BoxDetailVo> boxDetail(  @RequestParam("boxId") String boxId,
                                              @RequestParam("deviceType") String deviceType) {
        BoxDetailVo boxDetailVo = usingPileService.boxDetail(boxId, deviceType);
        return R.ok(boxDetailVo);
    }

    @PostMapping("/getBoxInfoPage")
    @ApiOperation("分页查询车辆站点列表")
    R<Page<BoxVO>> getBoxInfoPage(@RequestBody BoxInfoReqVO boxInfoReqVO) {
        Page<BoxVO> boxInfo = usingPileService.getBoxInfoPage(boxInfoReqVO);
        return R.ok(boxInfo);
    }

}
