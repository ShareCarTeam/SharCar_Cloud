package com.hcp.mp.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hcp.mp.domain.RidingCard;
import com.hcp.mp.domain.SysBanner;
import com.hcp.mp.domain.SysShortcut;
import com.hcp.mp.mapper.RidingCardMapper;
import com.hcp.mp.mapper.SysBannerMapper;
import com.hcp.mp.mapper.SysShortcutMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HomeService {

    @Autowired
    private SysBannerMapper bannerMapper;

    @Autowired
    private SysShortcutMapper shortcutMapper;

    @Autowired
    private RidingCardMapper ridingCardMapper;

    public List<Map<String, Object>> getShortcuts() {
        LambdaQueryWrapper<SysShortcut> query = new LambdaQueryWrapper<>();
        query.orderByAsc(SysShortcut::getSort);
        List<SysShortcut> list = shortcutMapper.selectList(query);
        return list.stream().map(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", item.getId());
            map.put("name", item.getName());
            map.put("icon", item.getIcon());
            map.put("actionUrl", item.getActionUrl());
            map.put("sort", item.getSort());
            return map;
        }).collect(Collectors.toList());
    }

    public List<Map<String, Object>> getBottomCards() {
        LambdaQueryWrapper<SysBanner> query = new LambdaQueryWrapper<>();
        query.eq(SysBanner::getType, "bottom");
        query.orderByAsc(SysBanner::getSort);
        List<SysBanner> list = bannerMapper.selectList(query);
        return list.stream().map(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", item.getId());
            map.put("title", item.getTitle());
            map.put("desc", item.getSubTitle());
            map.put("btnText", item.getBtnText());
            map.put("icon", item.getIcon());
            map.put("bgColor", item.getBgColor());
            map.put("actionUrl", item.getActionUrl());
            return map;
        }).collect(Collectors.toList());
    }
    
    public Map<String, Object> getPromotions() {
        Map<String, Object> data = new HashMap<>();
        data.put("title", "购卡用车更划算");
        data.put("moreUrl", "/pages/card/list");

        LambdaQueryWrapper<SysBanner> query = new LambdaQueryWrapper<>();
        query.eq(SysBanner::getType, "promotion");
        query.orderByAsc(SysBanner::getSort);
        List<SysBanner> list = bannerMapper.selectList(query);
        
        List<Map<String, Object>> cards = list.stream().map(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", item.getId());
            map.put("title", item.getTitle());
            map.put("subTitle", item.getSubTitle());
            map.put("subTitleColor", item.getSubTitleColor());
            map.put("btnText", item.getBtnText());
            map.put("actionUrl", item.getActionUrl());
            
            // Try to extract Card ID from actionUrl
            // Format: /pages/package/buy?id=101
            double price = 0.0;
            double originalPrice = 0.0;
            
            if (item.getActionUrl() != null && item.getActionUrl().contains("id=")) {
                try {
                    String idStr = item.getActionUrl().substring(item.getActionUrl().lastIndexOf("id=") + 3);
                    Long cardId = Long.parseLong(idStr);
                    RidingCard card = ridingCardMapper.selectById(cardId);
                    if (card != null) {
                        price = card.getPrice().doubleValue();
                        originalPrice = card.getOriginalPrice().doubleValue();
                    }
                } catch (Exception e) {
                    // Ignore parsing errors
                }
            }
            
            map.put("price", price); 
            map.put("originalPrice", originalPrice);
            map.put("unit", "元");
            return map;
        }).collect(Collectors.toList());
        
        data.put("cards", cards);
        return data;
    }
}
