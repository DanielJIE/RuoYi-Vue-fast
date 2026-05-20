package com.ruoyi.project.bookshare.service;

import java.util.List;
import com.ruoyi.project.bookshare.domain.BookShareBorrow;

public interface IBookShareBorrowService
{
    int applyBorrow(BookShareBorrow borrow);

    List<BookShareBorrow> selectMyBorrowList();

    int lendBook(Long id);

    int returnBook(Long id);

    int cancelBorrow(BookShareBorrow borrow);

    List<BookShareBorrow> selectAdminBorrowList(BookShareBorrow query);
}
