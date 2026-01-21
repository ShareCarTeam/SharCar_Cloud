package com.hcp.mp.controller;

import com.hcp.common.core.domain.R;
import com.hcp.mp.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 首页 Controller
 */
@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private HomeService homeService;

    @GetMapping("/shortcuts")
    public R<List<Map<String, Object>>> getShortcuts() {
        return R.ok(homeService.getShortcuts());
    }

    @GetMapping("/promotions")
    public R<Map<String, Object>> getPromotions() {
        return R.ok(homeService.getPromotions());
    }

    @GetMapping("/bottom-cards")
    public R<List<Map<String, Object>>> getBottomCards() {
        return R.ok(homeService.getBottomCards());
    }
}
