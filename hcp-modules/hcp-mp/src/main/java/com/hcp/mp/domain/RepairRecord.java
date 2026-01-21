package com.hcp.mp.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
@TableName("sys_repair_record")
public class RepairRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String bikeNo;
    private String faultIds; // JSON array or comma separated
    private String photoUrl;
    private Long userId;
    private String status; // 0: Pending, 1: Processing, 2: Completed
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
