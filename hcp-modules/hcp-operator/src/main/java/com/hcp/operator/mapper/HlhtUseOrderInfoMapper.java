package com.hcp.operator.mapper;

import java.util.List;
import com.hcp.operator.domain.HlhtUseOrderInfo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hcp.common.mybatisplus.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Param;

/**
 * 站点使用订单信息Mapper接口
 *
 * @author hcp
 * @date 2024-08-11
 */
public interface HlhtUseOrderInfoMapper extends BaseMapperX<HlhtUseOrderInfo>
{

    /**
     * 查询站点使用订单信息列表-分页
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息集合
     */
    IPage<HlhtUseOrderInfo> selectHlhtUseOrderInfoList(Page page,@Param("query") HlhtUseOrderInfo hlhtUseOrderInfo);
    /**
     * 查询站点使用订单信息列表
     *
     * @param hlhtUseOrderInfo 站点使用订单信息
     * @return 站点使用订单信息集合
     */
    List<HlhtUseOrderInfo> selectHlhtUseOrderInfoList(@Param("query") HlhtUseOrderInfo hlhtUseOrderInfo);

    /**
     * 批量删除站点使用订单信息
     *
     * @param orderNos 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHlhtUseOrderInfoByOrderNos(String[] orderNos);
}
