package com.hcp.mp.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_shortcut")
public class SysShortcut {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String icon;
    private String actionUrl;
    private Integer sort;
}
