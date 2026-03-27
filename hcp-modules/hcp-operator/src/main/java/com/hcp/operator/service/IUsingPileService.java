package com.hcp.operator.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.operator.domain.PileTotalResult;
import com.hcp.operator.domain.QueryChargePileVo;
import com.hcp.system.api.domain.UsingPile;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hcp.system.api.domain.vo.UsingPileVO;
import com.hcp.system.api.domain.vo.BoxDetailVo;
import com.hcp.system.api.domain.vo.BoxInfoReqVO;
import com.hcp.system.api.domain.vo.BoxVO;

/**
 * 使用车辆Service接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface IUsingPileService
{
    /**
     * 查询使用车辆
     *
     * @param carId 使用车辆主键
     * @return 使用车辆
     */
    UsingPile selectUsingPileByCarId(String carId);

    /**
     * 查询使用车辆列表-分页
     *
     * @param usingPile 使用车辆
     * @return 使用车辆集合
     */
    IPage<UsingPile> selectUsingPilePage(UsingPile usingPile);
    /**
     * 查询使用车辆列表
     *
     * @param usingPile 使用车辆
     * @return 使用车辆集合
     */
    List<UsingPile> selectUsingPileList(UsingPile usingPile);

    /**
     * 新增使用车辆
     *
     * @param usingPile 使用车辆
     * @return 结果
     */
    int insertUsingPile(UsingPile usingPile);

    /**
     * 修改使用车辆
     *
     * @param usingPile 使用车辆
     * @return 结果
     */
    int updateUsingPile(UsingPile usingPile);

    /**
     * 批量删除使用车辆
     *
     * @param carIds 需要删除的使用车辆主键集合
     * @return 结果
     */
    int deleteUsingPileByCarIds(String[] carIds);

    /**
     * 删除使用车辆信息
     *
     * @param carId 使用车辆主键
     * @return 结果
     */
    int deleteUsingPileByCarId(String carId);

    IPage<PileTotalResult> getUseTotalPage(QueryChargePileVo vo);

    List<PileTotalResult> getUseTotal(QueryChargePileVo vo);

    UsingPile getById(String carId);

    List<BoxVO> getBoxInfo(BoxInfoReqVO boxInfoReqVO);

    UsingPileVO queryUsingPileData(String carId);

    BoxDetailVo boxDetail(String boxId, String deviceType);

    Page<BoxVO> getBoxInfoPage(BoxInfoReqVO boxInfoReqVO);
}
