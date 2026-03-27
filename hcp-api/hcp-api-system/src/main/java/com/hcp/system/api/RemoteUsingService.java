package com.hcp.system.api;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.constant.ServiceNameConstants;
import com.hcp.common.core.domain.R;
import com.hcp.system.api.domain.Bo.FeeRangeTime;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.system.api.domain.vo.UsingPileVO;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;
import com.hcp.system.api.factory.RemoteUsingFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

/**
 * 用户使用服务
 *
 * @author vctgo
 */
@FeignClient(contextId = "remoteUseService", value = ServiceNameConstants.OPERATOR_SERVICE, fallbackFactory = RemoteUsingFallbackFactory.class)
public interface RemoteUsingService {
    /**
     * 更新设备心跳
     *
     * @param carId 车辆Id
     * @return 结果
     */
    @GetMapping("/use/heartBeat")
    R<String> saveHeartBeat(@RequestParam("carId") String carId);

    /**
     * 注册设备，查询设备是否在平台上
     *
     * @param carId 车辆Id
     * @return 结果
     */
    @GetMapping("/use/checkPile")
    R<UsingPile> checkPile(@RequestParam("carId") String carId);

    /**
     * 查询计费规则
     *
     * @param carId 车辆Id
     * @return 计费规则
     */
    @GetMapping("/use/feeInfo")
    R<List<FeeRangeTime>> getFeeInfo(@RequestParam("carId") String carId);

    /**
     * 插枪状态更新
     *
     * @param carId 车辆Id
     * @param box   盒子号
     * @param ControlInsert   1放入0拿出
     * @return 结果
     */
    @GetMapping("/use/ControlInsert")
    R<String> ControlInsert(@RequestParam("carId") String carId, @RequestParam("box") String box,
                        @RequestParam("ControlInsert") String ControlInsert);

    /**
     * 开始使用
     *
     * @param carId 车辆Id
     * @param box   盒子号
     * @param amount 使用金额
     * @param hour 使用时长
     * @return 结果
     */
    @GetMapping("/use/startUse")
    R<UsingOrder> startUse(@RequestParam("carId") String carId,
                                 @RequestParam("box") String box,
                                 @RequestParam("userId") Long userId,
                                 @RequestParam("amount") BigDecimal amount,
                                 @RequestParam("hour") Integer hour);

    /**
     * 结束使用
     *
     * @param carId 车辆Id
     * @param box   盒子号
     * @return 结果
     */
    @GetMapping("/use/stopUse")
    R<String> stopUse(@RequestParam("carId") String carId, @RequestParam("box") String box);

    /**
     * 订单信息
     *
     * @param orderId     订单编号
     * @param usingDistance  已走路程
     * @param startTime   开始时间 (yyyy-MM-dd HH:mm:ss)
     * @param endTime     结束时间 (yyyy-MM-dd HH:mm:ss)
     * @param useFee 费用金额
     * @param serviceFee  服务费
     * @param totalAmount 总费用
     * @param stopReason  结束时间
     * @return 结果
     */
    @GetMapping("/use/orderInfo")
    R<String> orderInfo(@RequestParam("orderId") String orderId, @RequestParam("usingDistance") Double usingDistance,
                        @RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime,
                        @RequestParam("useFee") BigDecimal useFee, @RequestParam("serviceFee") BigDecimal serviceFee,
                        @RequestParam("totalAmount") BigDecimal totalAmount, @RequestParam("stopReason") String stopReason);

    /**
     * 启动结果
     *
     * @param carId      小车Id
     * @param box        盒子号
     * @param orderId     订单号
     * @param startResult 启动结果
     * @param failReason  失败原因
     * @return 结果
     */
    @GetMapping("/use/startResult")
    R<String> startResult(@RequestParam("carId") String carId, @RequestParam("box") String box,
                          @RequestParam("orderId") String orderId, @RequestParam("startResult") String startResult,
                          @RequestParam("failReason") String failReason);

    /**
     * 停止使用结果
     *
     * @param carId     小车Id
     * @param box       盒子号
     * @param stopResult 停止结果
     * @param failReason 失败原因
     * @return 停止结果
     */
    @GetMapping("/use/stopResult")
    R<String> stopResult(@RequestParam("carId") String carId, @RequestParam("box") String box,
                         @RequestParam("stopResult") String stopResult, @RequestParam("failReason") String failReason);

    /**
     * 使用中心跳
     * @param carId 小车Id
     * @param box 盒子号
     * @param orderId 订单号
     * @param status 接口状态
     * @param soc soc
     * @param usingDistance 已走路程
     * @param usePrice 已使用金额
     * @return 结果
     */
    @GetMapping("/use/usingHeartBeat")
    R<String> usingHeartBeat(@RequestParam("carId") String carId, @RequestParam("box") String box,
                                @RequestParam("orderId") String orderId, @RequestParam("status") String status,
                                @RequestParam("soc") String soc, @RequestParam("usingDistance") Double usingDistance,
                                @RequestParam("usePrice") BigDecimal usePrice);
    @PostMapping("/use/getBoxInfo")
    R<List<BoxVO>> getBoxInfo(@RequestBody BoxInfoReqVO boxInfoReqVO);

    @GetMapping("/use/queryUsingPileData")
    R<UsingPileVO> queryUsingPileData(@RequestParam("carId") String carId);

    @GetMapping("/use/boxDetail")
    R<BoxDetailVo> boxDetail(@RequestParam("boxId") String boxId, @RequestParam("deviceType") String deviceType);

    @PostMapping("/use/getBoxInfoPage")
    R<Page<BoxVO>> getBoxInfoPage(@RequestBody BoxInfoReqVO boxInfoReqVO);


}
