package com.ruoyi.project.bookshare.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.bookshare.domain.BookShareBook;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.mapper.BookShareBookMapper;
import com.ruoyi.project.bookshare.service.IBookShareBookService;
import com.ruoyi.project.bookshare.service.ICommunityResidentService;

@Service
public class BookShareBookServiceImpl implements IBookShareBookService
{
    @Autowired
    private BookShareBookMapper bookMapper;

    @Autowired
    private ICommunityResidentService residentService;

    @Override
    public List<BookShareBook> selectBookList(BookShareBook query)
    {
        CommunityResident resident = residentService.getCurrentResident();
        query.setCommunityId(resident.getCommunityId());
        query.setIsDeleted("0");
        return bookMapper.selectBookList(query);
    }

    @Override
    public BookShareBook selectBookDetail(Long id)
    {
        CommunityResident resident = residentService.getCurrentResident();
        BookShareBook book = getBookRequired(id);
        if (!resident.getCommunityId().equals(book.getCommunityId()))
        {
            throw new ServiceException("不能查看其他小区的图书");
        }
        return book;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBook(BookShareBook book)
    {
        CommunityResident resident = residentService.getCurrentResident();
        fillBookOwnerInfo(book, resident);
        if (StringUtils.isBlank(book.getBookName()))
        {
            throw new ServiceException("书名不能为空");
        }
        book.setBookStatus("1");
        book.setBorrowCount(0);
        book.setIsDeleted("0");
        book.setCreateBy(SecurityUtils.getUsername());
        return bookMapper.insertBook(book);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBook(BookShareBook book)
    {
        CommunityResident resident = residentService.getCurrentResident();
        BookShareBook dbBook = getBookRequired(book.getId());
        checkOwner(dbBook);
        if ("2".equals(dbBook.getBookStatus()))
        {
            throw new ServiceException("图书借阅中，暂时不能修改");
        }
        book.setCommunityId(dbBook.getCommunityId());
        book.setOwnerUserId(dbBook.getOwnerUserId());
        book.setOwnerResidentId(dbBook.getOwnerResidentId());
        book.setOwnerName(dbBook.getOwnerName());
        book.setOwnerPhone(dbBook.getOwnerPhone());
        book.setOwnerBuilding(resident.getFullAddress());
        book.setBookStatus(dbBook.getBookStatus());
        book.setBorrowCount(dbBook.getBorrowCount());
        book.setIsDeleted(dbBook.getIsDeleted());
        book.setUpdateBy(SecurityUtils.getUsername());
        return bookMapper.updateBook(book);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int offShelfBook(Long id)
    {
        BookShareBook dbBook = getBookRequired(id);
        checkOwner(dbBook);
        if ("2".equals(dbBook.getBookStatus()))
        {
            throw new ServiceException("图书借阅中，不能下架");
        }
        return bookMapper.updateBookStatus(id, "3", SecurityUtils.getUsername());
    }

    @Override
    public List<BookShareBook> selectMyBookList()
    {
        CommunityResident resident = residentService.getCurrentResident();
        BookShareBook query = new BookShareBook();
        query.setCommunityId(resident.getCommunityId());
        query.setOwnerUserId(SecurityUtils.getUserId());
        query.setIsDeleted("0");
        return bookMapper.selectBookList(query);
    }

    @Override
    public List<BookShareBook> selectAdminBookList(BookShareBook query)
    {
        query.setIsDeleted("0");
        return bookMapper.selectBookList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int adminOffShelfBook(Long id)
    {
        BookShareBook dbBook = getBookRequired(id);
        if ("2".equals(dbBook.getBookStatus()))
        {
            throw new ServiceException("图书借阅中，不能强制下架");
        }
        return bookMapper.updateBookStatus(id, "3", SecurityUtils.getUsername());
    }

    private BookShareBook getBookRequired(Long id)
    {
        BookShareBook book = bookMapper.selectBookById(id);
        if (book == null || "1".equals(book.getIsDeleted()))
        {
            throw new ServiceException("图书不存在");
        }
        return book;
    }

    private void fillBookOwnerInfo(BookShareBook book, CommunityResident resident)
    {
        book.setCommunityId(resident.getCommunityId());
        book.setOwnerUserId(resident.getUserId());
        book.setOwnerResidentId(resident.getId());
        book.setOwnerName(resident.getRealName());
        book.setOwnerPhone(resident.getPhone());
        book.setOwnerBuilding(resident.getFullAddress());
    }

    private void checkOwner(BookShareBook book)
    {
        if (!SecurityUtils.getUserId().equals(book.getOwnerUserId()))
        {
            throw new ServiceException("只能操作自己发布的图书");
        }
    }
}
