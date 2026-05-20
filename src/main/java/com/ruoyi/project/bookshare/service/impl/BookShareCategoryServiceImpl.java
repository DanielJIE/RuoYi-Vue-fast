package com.ruoyi.project.bookshare.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.bookshare.domain.BookShareCategory;
import com.ruoyi.project.bookshare.mapper.BookShareCategoryMapper;
import com.ruoyi.project.bookshare.service.IBookShareCategoryService;

@Service
public class BookShareCategoryServiceImpl implements IBookShareCategoryService
{
    @Autowired
    private BookShareCategoryMapper categoryMapper;

    @Override
    public List<BookShareCategory> selectEnabledCategoryList()
    {
        return categoryMapper.selectEnabledCategoryList();
    }
}
