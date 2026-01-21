package com.hcp.mp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hcp.system.api.domain.ChargingOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

@Mapper
public interface OrderStatMapper extends BaseMapper<ChargingOrder> {

    @Select("SELECT " +
            "COUNT(1) as totalRides, " +
            "IFNULL(SUM(CAST(real_hour AS DECIMAL(10,2))), 0) as totalDuration, " +
            "IFNULL(SUM(consume_power), 0) as totalPower " +
            "FROM c_charging_order " +
            "WHERE user_id = #{userId} AND order_state IN ('5', '6', '7')")
    Map<String, Object> getUserStats(@Param("userId") Long userId);
}
