package com.ruoyi.project.hometown.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.hometown.domain.HometownCategory;

public interface HometownCategoryMapper
{
    List<HometownCategory> selectCategoryList(HometownCategory category);

    List<HometownCategory> selectEnabledCategoryList();

    HometownCategory selectCategoryById(Long id);

    int insertCategory(HometownCategory category);

    int updateCategory(HometownCategory category);

    int deleteCategoryByIds(@Param("ids") Long[] ids, @Param("updateBy") String updateBy);
}
