package com.ruoyi.project.hometown.service;

import java.util.List;
import com.ruoyi.project.hometown.domain.HometownCategory;

public interface IHometownCategoryService
{
    List<HometownCategory> selectEnabledCategoryList();

    List<HometownCategory> selectAdminCategoryList(HometownCategory category);

    HometownCategory selectCategoryById(Long id);

    int insertCategory(HometownCategory category);

    int updateCategory(HometownCategory category);

    int deleteCategoryByIds(Long[] ids);
}
