package com.hcp.mp.controller;

import com.hcp.common.core.domain.R;
import com.hcp.mp.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/repair")
public class RepairController {

    @Autowired
    private RepairService repairService;

    @GetMapping("/fault-types")
    public R<List<Map<String, Object>>> getFaultTypes() {
        return R.ok(repairService.getFaultTypes());
    }

    @PostMapping("/submit")
    public R<String> submit(@RequestBody Map<String, Object> body) {
        repairService.submitRepair(body);
        return R.ok(null, "提交成功");
    }
}
