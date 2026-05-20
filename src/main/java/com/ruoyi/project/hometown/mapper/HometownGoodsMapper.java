package com.ruoyi.project.hometown.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.hometown.domain.HometownGoods;

public interface HometownGoodsMapper
{
    List<HometownGoods> selectGoodsList(HometownGoods goods);

    HometownGoods selectGoodsById(Long id);

    int insertGoods(HometownGoods goods);

    int updateGoods(HometownGoods goods);

    int updateGoodsStatus(@Param("id") Long id, @Param("status") String status, @Param("updateBy") String updateBy);

    int deleteGoodsById(@Param("id") Long id, @Param("updateBy") String updateBy);

    int increaseViewCount(@Param("id") Long id, @Param("updateBy") String updateBy);
}
