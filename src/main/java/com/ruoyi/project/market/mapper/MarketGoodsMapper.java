package com.ruoyi.project.market.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.market.domain.MarketGoods;

public interface MarketGoodsMapper
{
    List<MarketGoods> selectGoodsList(MarketGoods goods);

    MarketGoods selectGoodsById(Long id);

    int insertGoods(MarketGoods goods);

    int updateGoods(MarketGoods goods);

    int updateGoodsStatus(@Param("id") Long id, @Param("status") String status, @Param("updateBy") String updateBy);

    int deleteGoodsById(@Param("id") Long id, @Param("updateBy") String updateBy);

    int increaseViewCount(@Param("id") Long id, @Param("updateBy") String updateBy);
}
