package com.hcp.mp.controller;

import com.hcp.common.core.domain.R;
import com.hcp.mp.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/card")
public class CardController {

    @Autowired
    private CardService cardService;

    @GetMapping("/list")
    public R<Map<String, Object>> list() {
        return R.ok(cardService.getCardList());
    }
}
