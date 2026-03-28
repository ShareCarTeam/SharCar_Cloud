package com.hcp.operator.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hcp.common.core.utils.poi.ExcelUtil;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.log.annotation.Log;
import com.hcp.common.log.enums.BusinessType;
import com.hcp.operator.domain.ManagerTotalDataVO;
import com.hcp.operator.domain.CarTotalResult;
import com.hcp.operator.domain.QueryUsingCarVo;
import com.hcp.operator.service.IUsingOrderService;
import com.hcp.operator.service.IUsingCarService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/total")
public class TotalDataController {
    private final static Logger logger = LoggerFactory.getLogger(TotalDataController.class);
    @Autowired
    private IUsingOrderService usingOrderService;
    @Resource
    private IUsingCarService usingCarService;

    @ApiOperation("经营管理-销售统计")
    @PostMapping("/getManageTotalData")
    @ResponseBody
    public AjaxResult getManageTotalData(@RequestBody QueryUsingCarVo vo){
        ManagerTotalDataVO managerTotalDataVO = usingOrderService.getManageTotalData(vo);
        return AjaxResult.success(managerTotalDataVO);
    }

    @ApiOperation(value = "获取收益统计列表")
    @PostMapping("/getUseTotal")
    public AjaxResult getUseTotal(@RequestBody QueryUsingCarVo vo) {
        logger.info("获取收益统计列表: {}", JSONUtil.toJsonStr(vo));

        IPage<CarTotalResult> carList = usingCarService.getUseTotalPage(vo);
        return AjaxResult.success(carList);
    }

    @GetMapping("/getTotalUserList")
    @ApiOperation("获取数据权限下用户")
    public AjaxResult getTotalUserList() {
        return AjaxResult.success();
    }

    @Log(title = "经营管理-下载统计列表", businessType = BusinessType.EXPORT)
    @PostMapping("/downloadManageTotalData")
    public void downloadManageTotalData(HttpServletResponse response, QueryUsingCarVo vo)
    {
        ManagerTotalDataVO managerTotalDataVO = usingOrderService.getManageTotalData(vo);
        ExcelUtil<ManagerTotalDataVO> util = new ExcelUtil<ManagerTotalDataVO>(ManagerTotalDataVO.class);
        List<ManagerTotalDataVO> list = new ArrayList<>();
        list.add(managerTotalDataVO);
        util.exportExcel(response, list, "经营管理-统计数据");
    }

    @Log(title = "经营管理-下载统计列表", businessType = BusinessType.EXPORT)
    @PostMapping("/downloadStationList")
    public void downloadStationList(HttpServletResponse response, QueryUsingCarVo vo)
    {
        List<CarTotalResult> carList = usingCarService.getUseTotal(vo);
        ExcelUtil<CarTotalResult> util = new ExcelUtil<CarTotalResult>(CarTotalResult.class);
        util.exportExcel(response, carList, "经营管理-站点数据");
    }
}
