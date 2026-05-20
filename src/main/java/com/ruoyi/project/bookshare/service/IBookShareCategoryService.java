package com.ruoyi.project.bookshare.service;

import java.util.List;
import com.ruoyi.project.bookshare.domain.BookShareCategory;

public interface IBookShareCategoryService
{
    List<BookShareCategory> selectEnabledCategoryList();
}
