package com.hcp.operator.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.domain.R;
import com.hcp.common.security.utils.SecurityUtils;
import com.hcp.operator.service.IOrderLogService;
import com.hcp.system.api.domain.OrderLog;
import com.hcp.system.api.domain.SysUser;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hcp.common.log.annotation.Log;
import com.hcp.common.log.enums.BusinessType;
import com.hcp.common.security.annotation.RequiresPermissions;
import com.hcp.system.api.domain.UsingOrder;
import com.hcp.operator.service.IUsingOrderService;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.core.utils.poi.ExcelUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 使用订单Controller
 *
 * @author hcp
 * @date 2024-08-06
 */
@RestController
@RequestMapping("/order")
public class UsingOrderController extends BaseController
{
    @Autowired
    private IUsingOrderService usingOrderService;

    @Resource
    IOrderLogService orderLogService;

    /**
     * 查询使用订单列表
     */
    @RequiresPermissions("operator:order:list")
    @GetMapping("/list")
    public AjaxResult list(UsingOrder usingOrder)
    {
        Long userId = SecurityUtils.getUserId();
        // 非管理员或未选择用户 则查询当前用户数据
        if (!SysUser.isAdmin(userId))
        {
            usingOrder.setUserId(userId);
        }
        IPage<UsingOrder> list = usingOrderService.selectUsingOrderPage(usingOrder);
        return AjaxResult.success(list);
    }

    /**
     * 导出使用订单列表
     */
    @RequiresPermissions("operator:order:export")
    @Log(title = "使用订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsingOrder usingOrder)
    {
        Long userId = SecurityUtils.getUserId();
        // 非管理员或未选择用户 则查询当前用户数据
        if (!SysUser.isAdmin(userId))
        {
            usingOrder.setUserId(userId);
        }
        List<UsingOrder> list = usingOrderService.selectUsingOrderList(usingOrder);
        ExcelUtil<UsingOrder> util = new ExcelUtil<UsingOrder>(UsingOrder.class);
        util.exportExcel(response, list, "使用订单数据");
    }

    /**
     * 获取使用订单详细信息
     */
    @RequiresPermissions("operator:order:query")
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") String orderId)
    {
        return success(usingOrderService.selectUsingOrderByOrderId(orderId));
    }

    @GetMapping(value = "getOrderByOrderNumber/{orderNumber}")
    public AjaxResult getOrderByOrderNumber(@PathVariable("orderNumber") String orderNumber)
    {
        return usingOrderService.selectUsingOrderByOrderNumber(orderNumber);
    }

    /**
     * 新增使用订单
     */
    @RequiresPermissions("operator:order:add")
    @Log(title = "使用订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsingOrder usingOrder)
    {
        return toAjax(usingOrderService.insertUsingOrder(usingOrder));
    }

    /**
     * 修改使用订单
     */
    @RequiresPermissions("operator:order:edit")
    @Log(title = "使用订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsingOrder usingOrder)
    {
        return toAjax(usingOrderService.updateUsingOrder(usingOrder));
    }

    /**
     * 删除使用订单
     */
    @RequiresPermissions("operator:order:remove")
    @Log(title = "使用订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable String[] orderIds)
    {
        return toAjax(usingOrderService.deleteUsingOrderByOrderIds(orderIds));
    }

    @ApiOperation("根据订单编号获取订单日志")
    @GetMapping("/queryOrderLogByOrderNumber")
    public R<List<OrderLog>> list(@RequestParam("orderNumber") String orderNumber)
    {
        List<OrderLog> orderLogList = orderLogService.queryOrderLogByOrderNumber(orderNumber);
        return R.ok(orderLogList);
    }

    /**
     * 查询使用订单列表
     */
    @PostMapping("/queryOrderList")
    public R<Page<UsingOrder>> queryOrderList(@RequestBody UsingOrder usingOrder)
    {
        Page<UsingOrder> list = usingOrderService.queryOrderList(usingOrder);
        return R.ok(list);
    }
}
