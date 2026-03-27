package com.hcp.operator.service.impl;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONObject;
import com.hcp.common.security.utils.SecurityUtils;
import com.hcp.operator.domain.PileTotalResult;
import com.hcp.operator.domain.QueryChargePileVo;
import com.hcp.operator.enums.SortTypeEnum;
import com.hcp.operator.service.IUsingPortService;
import com.hcp.operator.service.IChargingStationService;
import com.hcp.operator.service.ICustomPriceService;
import com.hcp.operator.utils.DistanceUtil;
import com.hcp.system.api.domain.UsingStation;
import com.hcp.system.api.domain.SysUser;
import com.hcp.system.api.domain.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.ChargingPileMapper;
import com.hcp.system.api.domain.UsingPile;
import com.hcp.operator.service.IUsingPileService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.core.text.Convert;
import com.hcp.common.core.utils.ServletUtils;
import com.hcp.common.mybatisplus.constant.MybatisPageConstants;

import javax.annotation.Resource;

/**
 * 使用车辆Service业务层处理
 *
 * @author hcp
 * @date 2024-08-06
 */
@Service
@Slf4j
public class UsingPileServiceImpl implements IUsingPileService
{
    @Autowired
    private UsingPileMapper usingPileMapper;
    @Resource
    private IUsingPortService usingPortService;
    @Resource
    IChargingStationService chargingStationService;
    @Resource
    ICustomPriceService customPriceService;

    /**
     * 查询使用车辆
     *
     * @param carId 使用车辆主键
     * @return 使用车辆
     */
    @Override
    public UsingPile selectUsingPileByCarId(String carId)
    {
        return usingPileMapper.selectById(carId);
    }

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingPile 使用车辆
     * @return 使用车辆
     */
    @Override
    public IPage<UsingPile> selectUsingPilePage(UsingPile usingPile)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return usingPileMapper.selectChargingPileList(mpPage,usingPile);
    }
    /**
     * 查询使用车辆列表
     *
     * @param usingPile 使用车辆
     * @return 使用车辆
     */
    @Override
    public List<UsingPile> selectUsingPileList(UsingPile usingPile)
    {
        return usingPileMapper.selectChargingPileList(usingPile);
    }

    /**
     * 新增使用车辆
     *
     * @param usingPile 使用车辆
     * @return 结果
     */

    @Override
    public int insertUsingPile(UsingPile usingPile)
    {
        return usingPileMapper.insert(usingPile);
    }

    /**
     * 修改使用车辆
     *
     * @param usingPile 使用车辆
     * @return 结果
     */
    @Override
    public int updateUsingPile(UsingPile usingPile)
    {
        return usingPileMapper.updateById(usingPile);
    }

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的使用车辆主键
     * @return 结果
     */
    @Override
    public int deleteUsingPileByCarIds(String[] carIds)
    {
        return usingPileMapper.deleteChargingPileByPileIds(carIds);
    }

    /**
     * 删除使用车辆信息
     *
     * @param carId 使用车辆主键
     * @return 结果
     */
    @Override
    public int deleteUsingPileByCarId(String carId)
    {
        return usingPileMapper.deleteById(carId);
    }

    @Override
    public IPage<PileTotalResult> getUseTotalPage(QueryChargePileVo vo) {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));

        mpPage.setCurrent(vo.getPageNum());
        Long userId = SecurityUtils.getUserId();
        // 非管理员或未选择用户 则查询当前用户数据
        if (!SysUser.isAdmin(userId) && vo.getUserId()==null)
        {
            vo.setUserId(userId);
        }
        IPage<PileTotalResult> pilePageList = usingPileMapper.getChargeTotal(mpPage, vo);
        return pilePageList;
    }

    @Override
    public List<PileTotalResult> getUseTotal(QueryChargePileVo vo) {

        Long userId = SecurityUtils.getUserId();
        // 非管理员或未选择用户 则查询当前用户数据
        if (!SysUser.isAdmin(userId) && vo.getUserId()==null)
        {
            vo.setUserId(userId);
        }
        List<PileTotalResult> pilePageList = usingPileMapper.getChargeTotal( vo);
        return pilePageList;
    }

    @Override
    public UsingPile getById(String carId) {
        return usingPileMapper.getById(carId);
    }

    @Override
    public List<BoxVO> getBoxInfo(BoxInfoReqVO boxInfoReqVO) {
        List<BoxVO> boxList = usingPileMapper.queryPlotInfoByVo(boxInfoReqVO);
        if (CollUtil.isEmpty(boxList)) {
            log.info("查询无使用小车数据!");
            return Collections.EMPTY_LIST;
        }
        // 返回给前端的站点
        List<BoxVO> returnBox = new ArrayList<>();
        for (BoxVO boxVo : boxList) {
            Long stationId = boxVo.getStationId();
            boxInfoReqVO.setStationId(stationId);
            // 计算距离
            boxVo.setDistance(DistanceUtil.getDistance(Double.parseDouble(boxInfoReqVO.getLng()), Double.parseDouble(boxInfoReqVO.getLat()), boxVo.getLng(), boxVo.getLat()));
            List<PilePortVO> ports = usingPortService.queryPortInfoVo(boxInfoReqVO);
            if (CollUtil.isEmpty(ports)) {
                returnBox.add(boxVo);
                continue;
            }
            // 计算距离
            boxVo.setDistance(DistanceUtil.getDistance(Double.parseDouble(boxInfoReqVO.getLng()), Double.parseDouble(boxInfoReqVO.getLat()), boxVo.getLng(), boxVo.getLat()));
            
            boxVo.setTotalNum(ports.size());
            // No fast/slow distinction anymore
            
            if (boxInfoReqVO.getDeviceType() == 4) {
                PriceVO priceDto = this.getPriceInfo(stationId.toString(), String.valueOf(boxInfoReqVO.getDeviceType()));
                if (ObjectUtil.isNotNull(priceDto)) {
                    boxVo.setPrice(priceDto.getPrice());
                    boxVo.setServicePrice(priceDto.getServicePrice());
                }
            } else {
                if (CollUtil.isNotEmpty(ports)  ){
                    PilePortVO pilePortVO = ports.get(0);
                    if (ObjectUtil.isNotEmpty(pilePortVO)){
                        float hours = pilePortVO.getHours();
                        boxVo.setPrice(hours);
                    }
                }
            }
            boxVo.setDeviceType(boxInfoReqVO.getDeviceType());
            returnBox.add(boxVo);
        }
        if (CollUtil.isNotEmpty(returnBox)) {
            if (SortTypeEnum.ONE.getCode().equals(boxInfoReqVO.getSortType())) {
                returnBox.sort(Comparator.comparing(BoxVO::getDistance));
            } else if (SortTypeEnum.ONE.getCode().equals(boxInfoReqVO.getSortType())) {
                returnBox.sort(Comparator.comparing(BoxVO::getPrice));
            } else {
                returnBox.sort(Comparator.comparing(BoxVO::getDistance));
                returnBox.sort(Comparator.comparing(BoxVO::getPrice));
            }

        }
        return returnBox;
    }


    private PriceVO getPriceInfo(String stationId, String deviceType) {
        PriceVO price = new PriceVO();
        UsingStation usingStation = chargingStationService.selectChargingStationByStationId(Long.valueOf(stationId));

            HashMap<String, String> map = new HashMap<>(4);
            map.put("plotId", stationId);
            map.put("deviceType", deviceType);
            float hour = DateUtil.hour(new Date(), true) + DateUtil.minute(new Date()) / 60f;
            log.info("当前获取到的时间:" + hour);
            LocalDateTime now = LocalDateTime.now();
            log.info("当前获取到的时间Local:" + hour);
            // 获取当前小时
            int hour1 = now.getHour();
            List<PriceVO> priceList = customPriceService.queryPriceByPlotId(map);
            log.info("价格列表:" + JSONObject.toJSONString(priceList));
            for (PriceVO customPrice : priceList) {
                String rangeTime = customPrice.getRangeTime();
                if (StrUtil.isNotBlank(rangeTime)) {
                    List<RangeTimeVO> timeDtoList = JSONUtil.toList(rangeTime, RangeTimeVO.class);
                    for (RangeTimeVO rangeTimeDto : timeDtoList) {
                        if (rangeTimeDto.getStartTime() <= hour1 && rangeTimeDto.getEndTime() > hour1) {
                            price = customPrice;
                            price.setStartTime(rangeTimeDto.getStartTime());
                            price.setEndTime(rangeTimeDto.getEndTime());
                            break;
                        }
                    }
                }
            }

        return price;
    }

    @Override
    public UsingPileVO queryUsingPileData(String carId) {
        return usingPileMapper.queryChargingPileData(carId);
    }

    @Override
    public BoxDetailVo boxDetail(String boxId, String deviceType) {
        HashMap<String, String> map = new HashMap<>(4);
        map.put("plotId", boxId);
        map.put("deviceType", deviceType);
        BoxDetailVo boxDetail = usingPileMapper.queryPlotDetailById(boxId);
        List<BoxPileVo> allBox = usingPileMapper.queryPileListById(map);
        Float price = 0f;
        Float servicePrice = 0f;
        Float hours = 0f;
        if (!allBox.isEmpty()) {
            if ("4".equals(deviceType)) {
                PriceVO priceDto = getPriceInfo(boxId, deviceType);
                if (ObjectUtil.isNotNull(priceDto)) {
                    price = priceDto.getPrice();
                    servicePrice = priceDto.getServicePrice();
                    boxDetail.setStartTime(priceDto.getStartTime());
                    boxDetail.setEndTime(priceDto.getEndTime());
                }
            } else {
                hours = allBox.stream().sorted(Comparator.comparing(BoxPileVo::getHours)).collect(Collectors.toList()).get(0).getHours();
            }
            
            boxDetail.setBoxList(allBox);
            Integer totalNum = 0;
            Integer notBusyNum = 0;
            for (BoxPileVo boxPileVo : allBox) {
                notBusyNum += boxPileVo.getNotBusyNum();
                totalNum += boxPileVo.getTotalNum();
            }
            boxDetail.setNotBusyNum(notBusyNum);
            boxDetail.setTotalNum(totalNum);
        }
        boxDetail.setPrice(price);
        boxDetail.setServicePrice(servicePrice);
        boxDetail.setHours(hours);
        return boxDetail;
    }

    @Override
    public Page<BoxVO> getBoxInfoPage(BoxInfoReqVO boxInfoReqVO) {
        Page page = new Page(boxInfoReqVO.getPageNo(),boxInfoReqVO.getPageSize());
        Page<BoxVO> boxPage = usingPileMapper.queryPlotInfoByPage(page,boxInfoReqVO);

        if (ObjectUtil.isEmpty(boxPage) || CollUtil.isEmpty(boxPage.getRecords())) {
            log.info("查询无车辆站点数据!");
            return boxPage;
        }
        List<BoxVO> boxList = boxPage.getRecords();
        for (BoxVO boxVo : boxList) {
            Long stationId = boxVo.getStationId();
            boxInfoReqVO.setStationId(stationId);
            // 计算距离
            boxVo.setDistance(DistanceUtil.getDistance(Double.parseDouble(boxInfoReqVO.getLng()), Double.parseDouble(boxInfoReqVO.getLat()), boxVo.getLng(), boxVo.getLat()));
            List<PilePortVO> ports = usingPortService.queryPortInfoVo(boxInfoReqVO);
            if (CollUtil.isEmpty(ports)) {
                continue;
            }
            boxVo.setDistance(DistanceUtil.getDistance(Double.parseDouble(boxInfoReqVO.getLng()), Double.parseDouble(boxInfoReqVO.getLat()), boxVo.getLng(), boxVo.getLat()));
            
            boxVo.setTotalNum(ports.size());
            
            if (4 == boxInfoReqVO.getDeviceType() ) {
                PriceVO priceDto = getPriceInfo(stationId.toString(), String.valueOf(boxInfoReqVO.getDeviceType()));
                if (ObjectUtil.isNotNull(priceDto)) {
                    boxVo.setPrice(priceDto.getPrice());
                    boxVo.setServicePrice(priceDto.getServicePrice());
                }
            } else {
                if (CollUtil.isNotEmpty(ports)  ){
                    PilePortVO pilePortVO = ports.get(0);
                    if (ObjectUtil.isNotEmpty(pilePortVO)){
                        float hours = pilePortVO.getHours();
                        boxVo.setPrice(hours);
                    }
                }
            }
            boxVo.setDeviceType(boxInfoReqVO.getDeviceType());
        }
        if (CollUtil.isNotEmpty(boxList)) {
            if (SortTypeEnum.ONE.getCode().equals(boxInfoReqVO.getSortType())) {
                boxList.sort(Comparator.comparing(BoxVO::getDistance));
            } else if (SortTypeEnum.ONE.getCode().equals(boxInfoReqVO.getSortType())) {
                boxList.sort(Comparator.comparing(BoxVO::getPrice));
            } else {
                boxList.sort(Comparator.comparing(BoxVO::getDistance));
                boxList.sort(Comparator.comparing(BoxVO::getPrice));
            }

        }

        return boxPage;
    }
}
