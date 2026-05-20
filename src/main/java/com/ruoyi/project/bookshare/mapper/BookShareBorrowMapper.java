package com.ruoyi.project.bookshare.mapper;

import java.util.List;
import com.ruoyi.project.bookshare.domain.BookShareBorrow;

public interface BookShareBorrowMapper
{
    List<BookShareBorrow> selectBorrowList(BookShareBorrow borrow);

    BookShareBorrow selectBorrowById(Long id);

    BookShareBorrow selectActiveBorrowByBookIdAndUserId(BookShareBorrow borrow);

    int insertBorrow(BookShareBorrow borrow);

    int updateBorrow(BookShareBorrow borrow);
}
