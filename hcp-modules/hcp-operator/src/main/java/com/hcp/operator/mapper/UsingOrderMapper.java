package com.hcp.operator.mapper;

import java.util.List;
import com.hcp.system.api.domain.UsingOrder;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.mybatisplus.mapper.BaseMapperX;
import com.hcp.operator.domain.ManagerTotalDataVO;
import com.hcp.operator.domain.QueryChargePileVo;
import org.apache.ibatis.annotations.Param;

/**
 * 使用订单Mapper接口
 *
 * @author hcp
 * @date 2024-08-06
 */
public interface UsingOrderMapper extends BaseMapperX<UsingOrder>
{
    /**
     * 查询使用订单列表-分页
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    IPage<UsingOrder> selectUsingOrderListPage(Page page, @Param("query") UsingOrder usingOrder);
    /**
     * 查询使用订单列表
     *
     * @param usingOrder 使用订单
     * @return 使用订单集合
     */
    List<UsingOrder> selectUsingOrderList(@Param("query") UsingOrder usingOrder);

    /**
     * 批量删除使用订单
     *
     * @param orderIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteUsingOrderByOrderIds(String[] orderIds);

    ManagerTotalDataVO getManageTotalData(@Param("pileVo") QueryChargePileVo pileVo);

    UsingOrder selectUsingOrderByOrderNumber(String orderNumber);

    UsingOrder findUsingOrder(@Param("carId") String carId, @Param("portId") Long portId, @Param("usingStatus") String usingStatus);
}
