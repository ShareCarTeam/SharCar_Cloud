package com.hcp.operator.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.hcp.common.core.context.SecurityContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hcp.common.log.annotation.Log;
import com.hcp.common.log.enums.BusinessType;
import com.hcp.common.security.annotation.RequiresPermissions;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.operator.service.IUsingPileService;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.core.utils.poi.ExcelUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 使用车辆Controller
 *
 * @author hcp
 * @date 2024-08-06
 */
@RestController
@RequestMapping("/pile")
public class UsingPileController extends BaseController
{
    @Autowired
    private IUsingPileService usingPileService;

    /**
     * 查询使用车辆列表
     */
    @RequiresPermissions("operator:pile:list")
    @GetMapping("/list")
    public AjaxResult list(UsingPile usingPile)
    {
        IPage<UsingPile> list = usingPileService.selectUsingPilePage(usingPile);
        return AjaxResult.success(list);
    }

    /**
     * 导出使用车辆列表
     */
    @RequiresPermissions("operator:pile:export")
    @Log(title = "使用车辆", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsingPile usingPile)
    {
        List<UsingPile> list = usingPileService.selectUsingPileList(usingPile);
        ExcelUtil<UsingPile> util = new ExcelUtil<UsingPile>(UsingPile.class);
        util.exportExcel(response, list, "使用车辆数据");
    }

    /**
     * 获取使用车辆详细信息
     */
    @RequiresPermissions("operator:pile:query")
    @GetMapping(value = "/{carId}")
    public AjaxResult getInfo(@PathVariable("carId") String carId)
    {
        return success(usingPileService.selectUsingPileByCarId(carId));
    }

    /**
     * 新增使用车辆
     */
    @RequiresPermissions("operator:pile:add")
    @Log(title = "使用车辆", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsingPile usingPile)
    {
        usingPile.setUserId(SecurityContextHolder.getUserId());
        return toAjax(usingPileService.insertUsingPile(usingPile));
    }

    /**
     * 修改使用车辆
     */
    @RequiresPermissions("operator:pile:edit")
    @Log(title = "使用车辆", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsingPile usingPile)
    {
        return toAjax(usingPileService.updateUsingPile(usingPile));
    }

    /**
     * 删除使用车辆
     */
    @RequiresPermissions("operator:pile:remove")
    @Log(title = "使用车辆", businessType = BusinessType.DELETE)
	@DeleteMapping("/{carIds}")
    public AjaxResult remove(@PathVariable String[] carIds)
    {
        return toAjax(usingPileService.deleteUsingPileByCarIds(carIds));
    }
}
