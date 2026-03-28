package com.hcp.operator.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.operator.domain.CarTotalResult;
import com.hcp.operator.domain.QueryUsingCarVo;
import com.hcp.system.api.domain.UsingCar;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hcp.system.api.domain.vo.UsingCarVO;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;

/**
 * 使用车辆Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IUsingCarService
{
    /**
     * 查询使用车辆
     *
     * @param carId 使用车辆主键
     * @return 使用车辆
     */
    UsingCar selectUsingCarByCarId(String carId);

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingCar 使用车辆
     * @return 使用车辆集合
     */
    IPage<UsingCar> selectUsingCarPage(UsingCar usingCar);
    /**
     * 查询使用车辆列表
     *
     * @param usingCar 使用车辆
     * @return 使用车辆集合
     */
    List<UsingCar> selectUsingCarList(UsingCar usingCar);

    /**
     * 新增使用车辆
     *
     * @param usingCar 使用车辆
     * @return 结果
     */
    int insertUsingCar(UsingCar usingCar);

    /**
     * 修改使用车辆
     *
     * @param usingCar 使用车辆
     * @return 结果
     */
    int updateUsingCar(UsingCar usingCar);

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的使用车辆主键集合
     * @return 结果
     */
    int deleteUsingCarByCarIds(String[] carIds);

    /**
     * 删除使用车辆信息
     *
     * @param carId 使用车辆主键
     * @return 结果
     */
    int deleteUsingCarByCarId(String carId);

    IPage<CarTotalResult> getUseTotalPage(QueryUsingCarVo vo);

    List<CarTotalResult> getUseTotal(QueryUsingCarVo vo);

    UsingCar getById(String carId);

    List<BoxVO> getBoxInfo(BoxInfoReqVO boxInfoReqVO);

    UsingCarVO queryUsingCarData(String carId);

    BoxDetailVo boxDetail(String boxId, String deviceType);

    Page<BoxVO> getBoxInfoPage(BoxInfoReqVO boxInfoReqVO);
}
