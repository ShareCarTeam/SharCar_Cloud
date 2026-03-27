package com.hcp.mp.controller;

import com.hcp.common.core.domain.R;
import com.hcp.mp.service.PricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/rule")
public class PricingController {

    @Autowired
    private PricingService pricingService;

    @GetMapping("/pricing")
    public R<Map<String, Object>> getPricing() {
        return R.ok(pricingService.getPricing());
    }
}
