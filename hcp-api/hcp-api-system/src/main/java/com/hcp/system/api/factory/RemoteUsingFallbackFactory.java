package com.hcp.system.api.factory;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.system.api.domain.Bo.FeeRangeTime;
import com.hcp.system.api.RemoteUsingService;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.system.api.domain.vo.UsingPileVO;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;
import com.hcp.system.api.domain.vo.ChargingPileVO;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

@Component
public class RemoteUsingFallbackFactory implements FallbackFactory<RemoteUsingService> {
    @Override
    public RemoteUsingService create(Throwable cause) {
        return new RemoteUsingService() {

            @Override
            public R<String> saveHeartBeat(String carId) {
                return R.fail("心跳信息处理失败" + cause.getMessage());
            }

            @Override
            public R<UsingPile> checkPile(String carId) {
                return R.fail("注册处理失败" + cause.getMessage());
            }

            @Override
            public R<List<FeeRangeTime>> getFeeInfo(String carId) {
                return R.fail("计费模型处理失败" + cause.getMessage());
            }

            @Override
            public R<String> ControlInsert(String carId, String box, String ControlInsert) {
                return R.fail("处理失败" + cause.getMessage());
            }

            @Override
            public R<UsingOrder> startUse(String carId, String box, Long userId, BigDecimal amount, Integer hour) {
                return R.fail("开始使用处理失败" + cause.getMessage());
            }


            @Override
            public R<String> stopUse(String carId, String box) {
                return R.fail("停止使用处理失败" + cause.getMessage());
            }

            @Override
            public R<String> orderInfo(String orderId, Double usingDistance, String startTime, String endTime, BigDecimal useFee, BigDecimal serviceFee, BigDecimal totalAmount, String stopReason) {
                return R.fail("订单信息处理失败" + cause.getMessage());
            }

            @Override
            public R<String> startResult(String carId, String box, String orderId, String startResult, String failReason) {
                return R.fail("使用结果处理失败" + cause.getMessage());
            }

            @Override
            public R<String> stopResult(String carId, String box, String stopResult, String failReason) {
                return R.fail("使用结束处理失败" + cause.getMessage());
            }

            @Override
            public R<String> usingHeartBeat(String carId, String box, String orderId, String status, String soc, Double usingDistance, BigDecimal usePrice) {
                return R.fail("使用中心跳信息处理失败" + cause.getMessage());
            }

            @Override
            public R<List<BoxVO>> getBoxInfo(BoxInfoReqVO boxInfoReqVO) {
                return R.fail("getBoxInfo失败" + cause.getMessage());
            }

            @Override
            public R<UsingPileVO> queryUsingPileData(String carId) {
                return R.fail("queryUsingPileData失败" + cause.getMessage());
            }

            @Override
            public R<BoxDetailVo> boxDetail(String boxId, String deviceType) {
                return R.fail("boxDetail失败" + cause.getMessage());
            }

            @Override
            public R<Page<BoxVO>> getBoxInfoPage(BoxInfoReqVO boxInfoReqVO) {
                return R.fail("getBoxInfoPage失败" + cause.getMessage());
            }
        };
    }
}
