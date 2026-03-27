package com.hcp.mp.service;

import com.hcp.mp.domain.FaultType;
import com.hcp.mp.domain.RepairRecord;
import com.hcp.mp.mapper.FaultTypeMapper;
import com.hcp.mp.mapper.RepairRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RepairService {

    @Autowired
    private FaultTypeMapper faultTypeMapper;

    @Autowired
    private RepairRecordMapper repairRecordMapper;

    public List<Map<String, Object>> getFaultTypes() {
        List<FaultType> list = faultTypeMapper.selectList(null);
        return list.stream().map(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", item.getId());
            map.put("name", item.getName());
            map.put("icon", item.getIcon());
            return map;
        }).collect(Collectors.toList());
    }

    public void submitRepair(Map<String, Object> body) {
        RepairRecord record = new RepairRecord();
        record.setBikeNo((String) body.get("bikeNo"));
        record.setPhotoUrl((String) body.get("photoUrl"));
        
        List<Integer> faultIds = (List<Integer>) body.get("faultIds");
        if (faultIds != null) {
            record.setFaultIds(faultIds.toString());
        }
        
        // TODO: get userId from context
        record.setUserId(1001L); // Mock
        record.setStatus("0");
        record.setCreateTime(new Date());
        
        repairRecordMapper.insert(record);
    }
}
