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
import com.hcp.system.api.domain.UsingCar;
import com.hcp.operator.service.IUsingCarService;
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
@RequestMapping("/car")
public class UsingCarController extends BaseController
{
    @Autowired
    private IUsingCarService usingCarService;

    /**
     * 查询使用车辆列表
     */
    @RequiresPermissions("operator:car:list")
    @GetMapping("/list")
    public AjaxResult list(UsingCar usingCar)
    {
        IPage<UsingCar> list = usingCarService.selectUsingCarPage(usingCar);
        return AjaxResult.success(list);
    }

    /**
     * 导出使用车辆列表
     */
    @RequiresPermissions("operator:car:export")
    @Log(title = "使用车辆", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsingCar usingCar)
    {
        List<UsingCar> list = usingCarService.selectUsingCarList(usingCar);
        ExcelUtil<UsingCar> util = new ExcelUtil<UsingCar>(UsingCar.class);
        util.exportExcel(response, list, "使用车辆数据");
    }

    /**
     * 获取使用车辆详细信息
     */
    @RequiresPermissions("operator:car:query")
    @GetMapping(value = "/{carId}")
    public AjaxResult getInfo(@PathVariable("carId") String carId)
    {
        return success(usingCarService.selectUsingCarByCarId(carId));
    }

    /**
     * 新增使用车辆
     */
    @RequiresPermissions("operator:car:add")
    @Log(title = "使用车辆", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsingCar usingCar)
    {
        usingCar.setUserId(SecurityContextHolder.getUserId());
        return toAjax(usingCarService.insertUsingCar(usingCar));
    }

    /**
     * 修改使用车辆
     */
    @RequiresPermissions("operator:car:edit")
    @Log(title = "使用车辆", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsingCar usingCar)
    {
        return toAjax(usingCarService.updateUsingCar(usingCar));
    }

    /**
     * 删除使用车辆
     */
    @RequiresPermissions("operator:car:remove")
    @Log(title = "使用车辆", businessType = BusinessType.DELETE)
	@DeleteMapping("/{carIds}")
    public AjaxResult remove(@PathVariable String[] carIds)
    {
        return toAjax(usingCarService.deleteUsingCarByCarIds(carIds));
    }
}
