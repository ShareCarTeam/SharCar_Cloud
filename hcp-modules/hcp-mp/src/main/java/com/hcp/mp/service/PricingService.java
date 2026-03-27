package com.hcp.mp.service;

import com.hcp.mp.mapper.PricingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PricingService {

    @Autowired
    private PricingMapper pricingMapper;

    public Map<String, Object> getPricing() {
        Map<String, Object> data = new HashMap<>();
        data.put("city", "默认城市"); // 可以从 Rule 中获取或配置

        Map<String, Object> defaultRule = pricingMapper.getDefaultRule();
        if (defaultRule == null) {
            return data;
        }

        Long ruleId = (Long) defaultRule.get("id");
        List<Map<String, Object>> prices = pricingMapper.getPricesByRuleId(ruleId);

        Map<String, Object> rules = new HashMap<>();
        Map<String, Object> weekday = new HashMap<>();
        
        // 解析价格逻辑 (简化版)
        // 假设 prices 中有一条基础价格
        if (!prices.isEmpty()) {
            Map<String, Object> firstPrice = prices.get(0);
            weekday.put("basePrice", firstPrice.get("price")); 
            weekday.put("baseDuration", firstPrice.get("time"));
            weekday.put("timePrice", firstPrice.get("price"));
            weekday.put("timeUnit", firstPrice.get("time"));
        } else {
            // 无定价规则时，返回0或抛出异常，这里返回0表示未配置
            weekday.put("basePrice", 0);
            weekday.put("baseDuration", 0);
            weekday.put("timePrice", 0);
            weekday.put("timeUnit", 0);
        }
        
        rules.put("weekday", weekday);
        rules.put("holiday", weekday); // 暂时复用
        data.put("rules", rules);

        List<Map<String, Object>> manageFees = new ArrayList<>();
        Map<String, Object> fee1 = new HashMap<>();
        fee1.put("name", "运营区外还车调度费");
        fee1.put("fee", "50元/单"); // 物流车调度费较高
        manageFees.add(fee1);
        data.put("manageFees", manageFees);

        return data;
    }
}
