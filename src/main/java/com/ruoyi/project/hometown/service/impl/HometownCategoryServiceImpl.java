package com.ruoyi.project.hometown.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.hometown.domain.HometownCategory;
import com.ruoyi.project.hometown.mapper.HometownCategoryMapper;
import com.ruoyi.project.hometown.service.IHometownCategoryService;

@Service
public class HometownCategoryServiceImpl implements IHometownCategoryService
{
    @Autowired
    private HometownCategoryMapper categoryMapper;

    @Override
    public List<HometownCategory> selectEnabledCategoryList()
    {
        return categoryMapper.selectEnabledCategoryList();
    }

    @Override
    public List<HometownCategory> selectAdminCategoryList(HometownCategory category)
    {
        category.setDelFlag("0");
        return categoryMapper.selectCategoryList(category);
    }

    @Override
    public HometownCategory selectCategoryById(Long id)
    {
        HometownCategory category = categoryMapper.selectCategoryById(id);
        if (category == null || "2".equals(category.getDelFlag()))
        {
            throw new ServiceException("分类不存在");
        }
        return category;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertCategory(HometownCategory category)
    {
        validateCategory(category);
        category.setDelFlag("0");
        category.setCreateBy(SecurityUtils.getUsername());
        return categoryMapper.insertCategory(category);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateCategory(HometownCategory category)
    {
        selectCategoryById(category.getId());
        validateCategory(category);
        category.setUpdateBy(SecurityUtils.getUsername());
        return categoryMapper.updateCategory(category);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteCategoryByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0)
        {
            throw new ServiceException("请选择要删除的分类");
        }
        return categoryMapper.deleteCategoryByIds(ids, SecurityUtils.getUsername());
    }

    private void validateCategory(HometownCategory category)
    {
        if (StringUtils.isBlank(category.getName()))
        {
            throw new ServiceException("分类名称不能为空");
        }
        if (category.getSortOrder() == null)
        {
            category.setSortOrder(0);
        }
        if (StringUtils.isBlank(category.getStatus()))
        {
            category.setStatus("0");
        }
    }
}
