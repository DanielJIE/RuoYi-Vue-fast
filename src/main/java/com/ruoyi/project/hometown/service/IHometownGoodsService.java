package com.ruoyi.project.hometown.service;

import java.util.List;
import com.ruoyi.project.hometown.domain.HometownGoods;

public interface IHometownGoodsService
{
    List<HometownGoods> selectGoodsList(HometownGoods query);

    HometownGoods selectGoodsDetail(Long id);

    int insertGoods(HometownGoods goods);

    int updateGoods(HometownGoods goods);

    int deleteGoodsById(Long id);

    List<HometownGoods> selectMyGoodsList(HometownGoods query);

    int updateMyGoodsStatus(HometownGoods goods);

    List<HometownGoods> selectAdminGoodsList(HometownGoods query);

    HometownGoods selectAdminGoodsDetail(Long id);

    int adminDeleteGoodsByIds(Long[] ids);
}
