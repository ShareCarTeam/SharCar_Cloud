package com.hcp.mp.controller;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hcp.common.core.domain.R;
import com.hcp.mp.domain.UserCard;
import com.hcp.mp.domain.UserCoupon;
import com.hcp.mp.domain.UserCredit;
import com.hcp.mp.mapper.UserCardMapper;
import com.hcp.mp.mapper.UserCouponMapper;
import com.hcp.mp.service.OrderStatService;
import com.hcp.mp.service.UserCreditService;
import com.hcp.system.api.RemoteMemberBalanceService;
import com.hcp.system.api.domain.MenberBalance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private RemoteMemberBalanceService remoteMemberBalanceService;
    
    @Autowired
    private UserCreditService userCreditService;
    
    @Autowired
    private OrderStatService orderStatService;

    @Autowired
    private UserCardMapper userCardMapper;

    @Autowired
    private UserCouponMapper userCouponMapper;

    @GetMapping("/assets")
    public R<Map<String, Object>> getAssets(@RequestParam("userId") Long userId) {
        Map<String, Object> data = new HashMap<>();
        
        // 1. 获取余额
        R<MenberBalance> balanceR = remoteMemberBalanceService.getMenberBalanceByUserId(userId);
        BigDecimal balance = (balanceR != null && balanceR.getData() != null) 
                ? balanceR.getData().getAmount() 
                : BigDecimal.ZERO;
        data.put("balance", balance);
        
        // 2. 获取积分
        LambdaQueryWrapper<UserCredit> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserCredit::getMemberId, userId);
        UserCredit userCredit = userCreditService.getOne(queryWrapper);
        int points = (userCredit != null) ? userCredit.getCredit() : 0;
        data.put("points", points);
        
        // 3. 优惠券数量 (未使用且未过期)
        LambdaQueryWrapper<UserCoupon> couponQuery = new LambdaQueryWrapper<>();
        couponQuery.eq(UserCoupon::getUserId, userId);
        couponQuery.eq(UserCoupon::getStatus, 0); // Unused
        couponQuery.ge(UserCoupon::getEndTime, new Date()); // Not expired
        Integer couponCount = userCouponMapper.selectCount(couponQuery);
        data.put("couponCount", couponCount);
        
        // 4. 套餐卡数量 (有效)
        LambdaQueryWrapper<UserCard> cardQuery = new LambdaQueryWrapper<>();
        cardQuery.eq(UserCard::getUserId, userId);
        cardQuery.eq(UserCard::getStatus, 1); // Valid
        cardQuery.ge(UserCard::getEndTime, new Date()); // Not expired
        Integer packageCount = userCardMapper.selectCount(cardQuery);
        data.put("packageCount", packageCount);
        
        return R.ok(data);
    }

    @GetMapping("/stats")
    public R<Map<String, Object>> getStats(@RequestParam("userId") Long userId) {
        return R.ok(orderStatService.getUserStats(userId));
    }
}
