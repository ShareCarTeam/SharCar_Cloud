package com.hcp.mp.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface PricingMapper {

    @Select("SELECT * FROM c_rule WHERE is_sys_give = 1 LIMIT 1")
    Map<String, Object> getDefaultRule();

    @Select("SELECT * FROM c_custom_price WHERE rule_id = #{ruleId}")
    List<Map<String, Object>> getPricesByRuleId(Long ruleId);
    
    @Select("SELECT * FROM c_rule WHERE id = #{id}")
    Map<String, Object> getRuleById(Long id);
}
