package com.ruoyi.project.market.service;

import java.util.List;
import com.ruoyi.project.market.domain.MarketCategory;

public interface IMarketCategoryService
{
    List<MarketCategory> selectEnabledCategoryList();

    List<MarketCategory> selectAdminCategoryList(MarketCategory category);

    MarketCategory selectCategoryById(Long id);

    int insertCategory(MarketCategory category);

    int updateCategory(MarketCategory category);

    int deleteCategoryByIds(Long[] ids);
}
