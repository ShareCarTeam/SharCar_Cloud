package com.hcp.mp.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;

@Data
@TableName("sys_riding_card")
public class RidingCard {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String description; // desc is reserved keyword
    private String tag;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private Integer days; // 有效天数
    private Integer sort;
}
