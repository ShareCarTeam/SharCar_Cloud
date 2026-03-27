package com.hcp.operator.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.hcp.system.api.domain.UsingPort;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hcp.common.log.annotation.Log;
import com.hcp.common.log.enums.BusinessType;
import com.hcp.common.security.annotation.RequiresPermissions;
import com.hcp.operator.service.IUsingPortService;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.core.utils.poi.ExcelUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 车辆端口Controller
 *
 * @author hcp
 * @date 2024-08-06
 */
@RestController
@RequestMapping("/port")
@Tag(name = "车辆端口接口")
public class UsingPortController extends BaseController
{
    @Autowired
    private IUsingPortService usingPortService;

    /**
     * 查询车辆端口列表
     */
    @RequiresPermissions("operator:order:list")
    @GetMapping("/list")
    @Operation(summary = "查询车辆端口列表")
    public AjaxResult list(UsingPort usingPort)
    {
        IPage<UsingPort> list = usingPortService.selectUsingPortPage(usingPort);
        return AjaxResult.success(list);
    }

    /**
     * 导出车辆端口列表
     */
    @RequiresPermissions("operator:port:export")
    @Log(title = "车辆端口", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsingPort usingPort)
    {
        List<UsingPort> list = usingPortService.selectUsingPortList(usingPort);
        ExcelUtil<UsingPort> util = new ExcelUtil<UsingPort>(UsingPort.class);
        util.exportExcel(response, list, "车辆端口数据");
    }

    /**
     * 获取车辆端口详细信息
     */
    @RequiresPermissions("operator:port:query")
    @GetMapping(value = "/{portId}")
    public AjaxResult getInfo(@PathVariable("portId") Long portId)
    {
        return success(usingPortService.selectUsingPortByPortId(portId));
    }

    /**
     * 新增车辆端口
     */
    @RequiresPermissions("operator:port:add")
    @Log(title = "车辆端口", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsingPort usingPort)
    {
        return toAjax(usingPortService.insertUsingPort(usingPort));
    }

    /**
     * 修改车辆端口
     */
    @RequiresPermissions("operator:port:edit")
    @Log(title = "车辆端口", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsingPort usingPort)
    {
        return toAjax(usingPortService.updateUsingPort(usingPort));
    }

    /**
     * 删除车辆端口
     */
    @RequiresPermissions("operator:port:remove")
    @Log(title = "车辆端口", businessType = BusinessType.DELETE)
	@DeleteMapping("/{portIds}")
    public AjaxResult remove(@PathVariable Long[] portIds)
    {
        return toAjax(usingPortService.deleteUsingPortByPortIds(portIds));
    }

    @RequiresPermissions("operator:port:edit")
    @Log(title = "端口开启或关闭", businessType = BusinessType.UPDATE)
    @PostMapping("/switchPort")
    @ApiImplicitParam(paramType = "header",name = "token",value = "身份认证Token")
    public AjaxResult switchPort(@ApiParam("端口id")@RequestParam Integer id, @ApiParam("开启1，关闭0")@RequestParam Integer type){

        return usingPortService.switchPort(id,type);
    }

    /**
     * 获取车辆端口详细信息
     */
    @GetMapping(value = "/info/{portId}")
    public AjaxResult portInfo(@PathVariable("portId") Long portId)
    {
        return AjaxResult.success(usingPortService.selectUsingPortByPortId(portId));
    }
}
