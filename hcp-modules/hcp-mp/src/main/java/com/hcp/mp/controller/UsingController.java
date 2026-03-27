package com.hcp.mp.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.system.api.RemoteUsingService;
import com.hcp.system.api.domain.vo.UsingPileVO;
import com.hcp.system.api.domain.vo.UsingPort;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;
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
@RequestMapping("/useing")
@Slf4j
@Api("使用列表相关接口")
public class UsingController extends BaseController {
    @Resource
    private RemoteUsingService remoteUsingService;

    @PostMapping("/getBoxInfoPage")
    @ApiOperation("分页查询使用列表")
    public R<Page<BoxVO>> getBoxInfoPage(@RequestBody BoxInfoReqVO boxInfoReqVO) {
        R<Page<BoxVO>> infoPage = remoteUsingService.getBoxInfoPage(boxInfoReqVO);
        return infoPage;
    }

    @PostMapping("/getBoxInfo")
    @ApiOperation("查询使用列表")
    public R<List<BoxVO>> getBoxInfo(@RequestBody BoxInfoReqVO boxInfoReqVO) {
        R<List<BoxVO>> info = remoteUsingService.getBoxInfo(boxInfoReqVO);
        return info;
    }



    @GetMapping("/getUsingPileData")
    public R<UsingPileVO> getUsingPileData(@RequestParam("key") String key) {
        R<UsingPileVO> data = remoteUsingService.queryUsingPileData(key);
        return  data;
    }

    @GetMapping("/boxDetail")
    @ApiOperation("查询使用详情")
    public R<BoxDetailVo> boxDetail(@RequestParam("boxId") String boxId,
                                      @RequestParam("deviceType") String deviceType) {
        R<BoxDetailVo> detailVoR = remoteUsingService.boxDetail(boxId, deviceType);
        return detailVoR;
    }

    @PostMapping("/getNearbyVehicles")
    @ApiOperation("查询附近使用车辆")
    public R<Map<String, Object>> getNearbyVehicles(@RequestBody Map<String, Object> params) {
        BoxInfoReqVO req = new BoxInfoReqVO();
        if (params.get("lat") != null) req.setLat(params.get("lat").toString());
        if (params.get("lng") != null) req.setLng(params.get("lng").toString());
        if (params.get("distance") != null) req.setDistance(params.get("distance").toString());
        
        req.setPageNo(1);
        req.setPageSize(20); // Limit to 20 nearby vehicles

        R<Page<BoxVO>> result = remoteUsingService.getBoxInfoPage(req);
        
        Map<String, Object> data = new HashMap<>();
        List<Map<String, Object>> records = new ArrayList<>();

        if (result != null && result.getData() != null) {
            for (BoxVO box : result.getData().getRecords()) {
                Map<String, Object> vehicle = new HashMap<>();
                vehicle.put("vehicleId", "L" + box.getStationId());
                vehicle.put("latitude", box.getLat());
                vehicle.put("longitude", box.getLng());
                // BoxVO doesn't have battery, assume 100% or calculate from piles if needed
                vehicle.put("battery", 100); 
                vehicle.put("type", box.getStationName() != null ? box.getStationName() : "Logistics Van");
                vehicle.put("address", box.getAddress());
                records.add(vehicle);
            }
        }

        data.put("records", records);
        return R.ok(data);
    }



}
