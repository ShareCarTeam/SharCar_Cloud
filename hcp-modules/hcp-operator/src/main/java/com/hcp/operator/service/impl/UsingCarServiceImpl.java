package com.hcp.operator.service.impl;

import java.util.*;

import com.hcp.operator.domain.CarTotalResult;
import com.hcp.operator.domain.QueryUsingCarVo;
import com.hcp.operator.service.IUsingPortService;
import com.hcp.operator.service.IUsingStationService;
import com.hcp.operator.service.ICustomPriceService;
import com.hcp.system.api.domain.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcp.operator.mapper.UsingCarMapper;
import com.hcp.system.api.domain.UsingCar;
import com.hcp.operator.service.IUsingCarService;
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
public class UsingCarServiceImpl implements IUsingCarService
{
    @Autowired
    private UsingCarMapper usingCarMapper;
    @Resource
    private IUsingPortService usingPortService;
    @Resource
    IUsingStationService usingStationService;
    @Resource
    ICustomPriceService customPriceService;

    /**
     * 查询使用车辆
     *
     * @param carId 使用车辆主键
     * @return 使用车辆
     */
    @Override
    public UsingCar selectUsingCarByCarId(String carId)
    {
        return usingCarMapper.selectById(carId);
    }

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingCar 使用车辆
     * @return 使用车辆
     */
    @Override
    public IPage<UsingCar> selectUsingCarPage(UsingCar usingCar)
    {
        Page mpPage =new Page(Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM),1L)
                ,Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE),10L));
        return usingCarMapper.selectUsingCarList(mpPage,usingCar);
    }
    /**
     * 查询使用车辆列表
     *
     * @param usingCar 使用车辆
     * @return 使用车辆
     */
    @Override
    public List<UsingCar> selectUsingCarList(UsingCar usingCar)
    {
        return usingCarMapper.selectUsingCarList(usingCar);
    }

    /**
     * 新增使用车辆
     *
     * @param usingCar 使用车辆
     * @return 结果
     */
    @Override
    public int insertUsingCar(UsingCar usingCar)
    {
        return usingCarMapper.insert(usingCar);
    }

    /**
     * 修改使用车辆
     *
     * @param usingCar 使用车辆
     * @return 结果
     */
    @Override
    public int updateUsingCar(UsingCar usingCar)
    {
        return usingCarMapper.updateById(usingCar);
    }

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的使用车辆主键集合
     * @return 结果
     */
    @Override
    public int deleteUsingCarByCarIds(String[] carIds)
    {
        return usingCarMapper.deleteUsingCarByCarIds(carIds);
    }

    /**
     * 删除使用车辆信息
     *
     * @param carId 使用车辆主键
     * @return 结果
     */
    @Override
    public int deleteUsingCarByCarId(String carId)
    {
        return usingCarMapper.deleteById(carId);
    }

    @Override
    public IPage<CarTotalResult> getUseTotalPage(QueryUsingCarVo vo) {
        long pageNum = vo.getPageNum() > 0 ? vo.getPageNum() : Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM), 1L);
        long pageSize = vo.getPageSize() > 0 ? vo.getPageSize() : Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE), 10L);
        Page mpPage = new Page(pageNum, pageSize);
        return usingCarMapper.getUseTotal(mpPage, vo);
    }

    @Override
    public List<CarTotalResult> getUseTotal(QueryUsingCarVo vo) {
        return usingCarMapper.getUseTotal(vo);
    }

    @Override
    public UsingCar getById(String carId) {
        return usingCarMapper.getById(carId);
    }

    @Override
    public List<BoxVO> getBoxInfo(BoxInfoReqVO boxInfoReqVO) {
        return usingCarMapper.queryBoxInfoByVo(boxInfoReqVO);
    }

    @Override
    public UsingCarVO queryUsingCarData(String carId) {
        return usingCarMapper.queryUsingCarData(carId);
    }

    @Override
    public BoxDetailVo boxDetail(String boxId, String deviceType) {
        return usingCarMapper.queryBoxDetailById(boxId);
    }

    @Override
    public Page<BoxVO> getBoxInfoPage(BoxInfoReqVO boxInfoReqVO) {
        long pageNo = boxInfoReqVO.getPageNo() > 0 ? boxInfoReqVO.getPageNo() : Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_NUM), 1L);
        long pageSize = boxInfoReqVO.getPageSize() > 0 ? boxInfoReqVO.getPageSize() : Convert.toLong(ServletUtils.getParameterToInt(MybatisPageConstants.PAGE_SIZE), 10L);
        Page mpPage = new Page(pageNo, pageSize);
        return usingCarMapper.queryBoxInfoByPage(mpPage, boxInfoReqVO);
    }
}
