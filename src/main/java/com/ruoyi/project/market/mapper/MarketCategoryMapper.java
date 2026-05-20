package com.ruoyi.project.market.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.market.domain.MarketCategory;

public interface MarketCategoryMapper
{
    List<MarketCategory> selectCategoryList(MarketCategory category);

    List<MarketCategory> selectEnabledCategoryList();

    MarketCategory selectCategoryById(Long id);

    int insertCategory(MarketCategory category);

    int updateCategory(MarketCategory category);

    int deleteCategoryByIds(@Param("ids") Long[] ids, @Param("updateBy") String updateBy);
}
