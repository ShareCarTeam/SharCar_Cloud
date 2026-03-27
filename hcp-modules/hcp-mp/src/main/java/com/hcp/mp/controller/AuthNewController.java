package com.hcp.mp.controller;

import com.hcp.common.core.domain.R;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthNewController {

    @PostMapping("/wechat-login")
    public R<Map<String, Object>> wechatLogin(@RequestBody Map<String, Object> body) {
        Map<String, Object> data = new HashMap<>();
        data.put("token", "user_token_abc123");
        data.put("phone", "138****8888");
        
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", 1001);
        userInfo.put("nickname", "Wechat User");
        
        data.put("userInfo", userInfo);
        
        return R.ok(data);
    }
}
