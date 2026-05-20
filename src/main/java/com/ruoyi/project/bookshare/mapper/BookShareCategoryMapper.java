package com.ruoyi.project.bookshare.mapper;

import java.util.List;
import com.ruoyi.project.bookshare.domain.BookShareCategory;

public interface BookShareCategoryMapper
{
    List<BookShareCategory> selectEnabledCategoryList();
}
