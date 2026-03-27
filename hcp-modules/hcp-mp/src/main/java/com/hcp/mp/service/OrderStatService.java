package com.hcp.mp.service;

import com.hcp.mp.mapper.OrderStatMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class OrderStatService {

    @Autowired
    private OrderStatMapper orderStatMapper;

    public Map<String, Object> getUserStats(Long userId) {
        Map<String, Object> dbStats = orderStatMapper.getUserStats(userId);
        
        long totalRides = (long) dbStats.get("totalRides");
        BigDecimal totalDuration = (BigDecimal) dbStats.get("totalDuration"); // 分钟
        BigDecimal totalPower = (BigDecimal) dbStats.get("totalPower");

        // 估算逻辑 (物流车)
        // 假设平均时速 30km/h，即 0.5km/min
        double distancePerMin = 0.5;
        double totalDistance = totalDuration.doubleValue() * distancePerMin;

        // 物流车驾驶消耗热量较少，或者此处可改为“节省燃油(L)”等概念，但为了兼容API结构，暂时保留字段
        // 假设消耗热量 5kcal/km (驾驶消耗)
        double totalCalories = totalDistance * 5;

        // 假设减碳 0.3kg/km (对比燃油货车)
        double carbonSaved = totalDistance * 0.3;

        Map<String, Object> result = new HashMap<>();
        result.put("totalRides", totalRides);
        result.put("totalDistance", Math.round(totalDistance * 10.0) / 10.0);
        result.put("totalCalories", Math.round(totalCalories * 10.0) / 10.0);
        result.put("carbonSaved", Math.round(carbonSaved * 10.0) / 10.0);
        
        return result;
    }
}
