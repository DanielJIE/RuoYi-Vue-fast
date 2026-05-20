package com.ruoyi.project.market.service;

import java.util.List;
import com.ruoyi.project.market.domain.MarketGoods;

public interface IMarketGoodsService
{
    List<MarketGoods> selectGoodsList(MarketGoods query);

    MarketGoods selectGoodsDetail(Long id);

    int insertGoods(MarketGoods goods);

    int updateGoods(MarketGoods goods);

    int deleteGoodsById(Long id);

    List<MarketGoods> selectMyGoodsList(MarketGoods query);

    int updateMyGoodsStatus(MarketGoods goods);

    List<MarketGoods> selectAdminGoodsList(MarketGoods query);

    MarketGoods selectAdminGoodsDetail(Long id);

    int adminDeleteGoodsByIds(Long[] ids);
}
