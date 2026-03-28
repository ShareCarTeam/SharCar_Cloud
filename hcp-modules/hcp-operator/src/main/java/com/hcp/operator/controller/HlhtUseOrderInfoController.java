package com.hcp.operator.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.hcp.operator.domain.HlhtUseOrderInfo;
import com.hcp.operator.service.IHlhtUseOrderInfoService;
import com.hcp.common.core.web.controller.BaseController;
import com.hcp.common.core.web.domain.AjaxResult;
import com.hcp.common.core.utils.poi.ExcelUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 站点使用订单信息Controller
 *
 * @author hcp
 * @date 2024-08-11
 */
@RestController
@RequestMapping("/orderInfo")
public class HlhtUseOrderInfoController extends BaseController
{
    @Autowired
    private IHlhtUseOrderInfoService hlhtUseOrderInfoService;

    /**
     * 查询站点使用订单信息列表
     */
    @RequiresPermissions("operator:orderInfo:list")
    @GetMapping("/list")
    public AjaxResult list(HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        IPage<HlhtUseOrderInfo> list = hlhtUseOrderInfoService.selectHlhtUseOrderInfoPage(hlhtUseOrderInfo);
        return AjaxResult.success(list);
    }

    /**
     * 导出站点使用订单信息列表
     */
    @RequiresPermissions("operator:orderInfo:export")
    @Log(title = "站点使用订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        List<HlhtUseOrderInfo> list = hlhtUseOrderInfoService.selectHlhtUseOrderInfoList(hlhtUseOrderInfo);
        ExcelUtil<HlhtUseOrderInfo> util = new ExcelUtil<HlhtUseOrderInfo>(HlhtUseOrderInfo.class);
        util.exportExcel(response, list, "站点使用订单信息数据");
    }

    /**
     * 获取站点使用订单信息详细信息
     */
    @RequiresPermissions("operator:orderInfo:query")
    @GetMapping(value = "/{orderNo}")
    public AjaxResult getInfo(@PathVariable("orderNo") String orderNo)
    {
        return success(hlhtUseOrderInfoService.selectHlhtUseOrderInfoByOrderNo(orderNo));
    }

    /**
     * 新增站点使用订单信息
     */
    @RequiresPermissions("operator:orderInfo:add")
    @Log(title = "站点使用订单信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        return toAjax(hlhtUseOrderInfoService.insertHlhtUseOrderInfo(hlhtUseOrderInfo));
    }

    /**
     * 修改站点使用订单信息
     */
    @RequiresPermissions("operator:orderInfo:edit")
    @Log(title = "站点使用订单信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HlhtUseOrderInfo hlhtUseOrderInfo)
    {
        return toAjax(hlhtUseOrderInfoService.updateHlhtUseOrderInfo(hlhtUseOrderInfo));
    }

    /**
     * 删除站点使用订单信息
     */
    @RequiresPermissions("operator:orderInfo:remove")
    @Log(title = "站点使用订单信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderNos}")
    public AjaxResult remove(@PathVariable String[] orderNos)
    {
        return toAjax(hlhtUseOrderInfoService.deleteHlhtUseOrderInfoByOrderNos(orderNos));
    }
}
