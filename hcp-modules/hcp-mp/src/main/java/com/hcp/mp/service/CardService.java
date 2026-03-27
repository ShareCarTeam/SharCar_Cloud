package com.hcp.mp.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hcp.mp.domain.RidingCard;
import com.hcp.mp.mapper.RidingCardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CardService {

    @Autowired
    private RidingCardMapper cardMapper;

    public Map<String, Object> getCardList() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalSavings", 0.0); // 暂无累计节省数据

        LambdaQueryWrapper<RidingCard> query = new LambdaQueryWrapper<>();
        query.orderByAsc(RidingCard::getSort);
        List<RidingCard> list = cardMapper.selectList(query);

        List<Map<String, Object>> hotCards = new ArrayList<>();
        List<Map<String, Object>> moreCards = new ArrayList<>();

        // 简单逻辑：前两个是热门
        for (int i = 0; i < list.size(); i++) {
            RidingCard card = list.get(i);
            Map<String, Object> map = new HashMap<>();
            map.put("id", card.getId());
            map.put("name", card.getName());
            map.put("desc", card.getDescription());
            map.put("tag", card.getTag());
            map.put("price", card.getPrice());
            map.put("originalPrice", card.getOriginalPrice());
            
            if (i < 2) {
                hotCards.add(map);
            } else {
                moreCards.add(map);
            }
        }

        data.put("hotCards", hotCards);
        data.put("moreCards", moreCards);
        return data;
    }
    
    // 供 HomeService 调用
    public List<Map<String, Object>> getPromotedCards() {
        // ... logic to get cards for home page ...
        // 复用 getCardList 的逻辑或者新写
        return new ArrayList<>();
    }
}
