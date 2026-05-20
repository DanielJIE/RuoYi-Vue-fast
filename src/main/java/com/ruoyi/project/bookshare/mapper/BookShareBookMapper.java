package com.ruoyi.project.bookshare.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.project.bookshare.domain.BookShareBook;

public interface BookShareBookMapper
{
    List<BookShareBook> selectBookList(BookShareBook book);

    BookShareBook selectBookById(Long id);

    int insertBook(BookShareBook book);

    int updateBook(BookShareBook book);

    int updateBookStatus(@Param("id") Long id, @Param("bookStatus") String bookStatus, @Param("updateBy") String updateBy);

    int increaseBorrowCount(@Param("id") Long id, @Param("updateBy") String updateBy);
}
