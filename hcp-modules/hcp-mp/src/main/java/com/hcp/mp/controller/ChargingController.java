package com.hcp.mp.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.system.api.RemoteChargingService;
import com.hcp.system.api.domain.vo.ChargingPileVO;
import com.hcp.system.api.domain.vo.PlotDetailVo;
import com.hcp.system.api.domain.vo.PlotInfoReqVO;
import com.hcp.system.api.domain.vo.PlotVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/charging")
@Slf4j
@Api("充电桩列表相关接口")
public class ChargingController extends BaseController {
    @Resource
    private RemoteChargingService remoteChargingService;

    @PostMapping("/getPlotInfoPage")
    @ApiOperation("分页查询充电桩列表")
    public R<Page<PlotVO>> getPlotInfoPage(@RequestBody PlotInfoReqVO plotInfoReqVO) {
        R<Page<PlotVO>> infoPage = remoteChargingService.getPlotInfoPage(plotInfoReqVO);
        return infoPage;
    }

    @PostMapping("/getPlotInfo")
    @ApiOperation("查询充电桩列表")
    public R<List<PlotVO>> getPlotInfo(@RequestBody PlotInfoReqVO plotInfoReqVO) {
        R<List<PlotVO>> info = remoteChargingService.getPlotInfo(plotInfoReqVO);
        return info;
    }



    @GetMapping("/getChargingPileData")
    public R<ChargingPileVO> getChargingPileData(@RequestParam("key") String key) {
        R<ChargingPileVO> data = remoteChargingService.queryChargingPileData(key);
        return  data;
    }

    @GetMapping("/plotDetail")
    public R<PlotDetailVo> plotDetail(@RequestParam("plotId") String plotId,
                                      @RequestParam("deviceType") String deviceType) {
        R<PlotDetailVo> detailVoR = remoteChargingService.plotDetail(plotId, deviceType);
        return detailVoR;
    }

    @PostMapping("/getNearbyVehicles")
    public R<Map<String, Object>> getNearbyVehicles(@RequestBody Map<String, Object> params) {
        PlotInfoReqVO req = new PlotInfoReqVO();
        if (params.get("lat") != null) req.setLat(Float.parseFloat(params.get("lat").toString()));
        if (params.get("lng") != null) req.setLng(Float.parseFloat(params.get("lng").toString()));
        if (params.get("distance") != null) req.setDistance(Double.parseDouble(params.get("distance").toString()));
        
        req.setPageNo(1);
        req.setPageSize(20); // Limit to 20 nearby vehicles

        R<Page<PlotVO>> result = remoteChargingService.getPlotInfoPage(req);
        
        Map<String, Object> data = new HashMap<>();
        List<Map<String, Object>> records = new ArrayList<>();

        if (result != null && result.getData() != null) {
            for (PlotVO plot : result.getData().getRecords()) {
                Map<String, Object> vehicle = new HashMap<>();
                vehicle.put("vehicleId", "L" + plot.getStationId());
                vehicle.put("latitude", plot.getLat());
                vehicle.put("longitude", plot.getLng());
                // PlotVO doesn't have battery, assume 100% or calculate from piles if needed
                vehicle.put("battery", 100); 
                vehicle.put("type", plot.getStationName() != null ? plot.getStationName() : "Logistics Van");
                vehicle.put("address", plot.getAddress());
                records.add(vehicle);
            }
        }

        data.put("records", records);
        return R.ok(data);
    }



}
