package com.hcp.mp.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_banner")
public class SysBanner {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String imageUrl; // 对于本地图片可以是路径
    private String actionUrl;
    private String type; // top, bottom, promotion
    private Integer sort;
    private String bgColor;
    private String icon;
    private String btnText;
    private String subTitle;
    private String subTitleColor;
}
