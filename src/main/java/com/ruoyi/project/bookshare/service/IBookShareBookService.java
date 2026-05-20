package com.ruoyi.project.bookshare.service;

import java.util.List;
import com.ruoyi.project.bookshare.domain.BookShareBook;

public interface IBookShareBookService
{
    List<BookShareBook> selectBookList(BookShareBook query);

    BookShareBook selectBookDetail(Long id);

    int insertBook(BookShareBook book);

    int updateBook(BookShareBook book);

    int offShelfBook(Long id);

    List<BookShareBook> selectMyBookList();

    List<BookShareBook> selectAdminBookList(BookShareBook query);

    int adminOffShelfBook(Long id);
}
