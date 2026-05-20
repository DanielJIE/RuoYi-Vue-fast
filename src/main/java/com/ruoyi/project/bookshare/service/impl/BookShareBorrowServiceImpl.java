package com.ruoyi.project.bookshare.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.project.bookshare.domain.BookShareBook;
import com.ruoyi.project.bookshare.domain.BookShareBorrow;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.mapper.BookShareBookMapper;
import com.ruoyi.project.bookshare.mapper.BookShareBorrowMapper;
import com.ruoyi.project.bookshare.service.IBookShareBorrowService;
import com.ruoyi.project.bookshare.service.ICommunityResidentService;

@Service
public class BookShareBorrowServiceImpl implements IBookShareBorrowService
{
    @Autowired
    private BookShareBorrowMapper borrowMapper;

    @Autowired
    private BookShareBookMapper bookMapper;

    @Autowired
    private ICommunityResidentService residentService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int applyBorrow(BookShareBorrow borrow)
    {
        CommunityResident resident = residentService.getCurrentResident();
        BookShareBook book = getBookRequired(borrow.getBookId());
        if (!resident.getCommunityId().equals(book.getCommunityId()))
        {
            throw new ServiceException("只能借阅本小区图书");
        }
        if (SecurityUtils.getUserId().equals(book.getOwnerUserId()))
        {
            throw new ServiceException("不能借阅自己发布的图书");
        }
        if (!"1".equals(book.getBookStatus()))
        {
            throw new ServiceException("当前图书不可借阅");
        }
        BookShareBorrow checkBorrow = new BookShareBorrow();
        checkBorrow.setBookId(book.getId());
        checkBorrow.setBorrowUserId(SecurityUtils.getUserId());
        BookShareBorrow active = borrowMapper.selectActiveBorrowByBookIdAndUserId(checkBorrow);
        if (active != null)
        {
            throw new ServiceException("你已提交过该图书的借阅申请");
        }
        borrow.setCommunityId(book.getCommunityId());
        borrow.setBookId(book.getId());
        borrow.setBookName(book.getBookName());
        borrow.setOwnerUserId(book.getOwnerUserId());
        borrow.setOwnerName(book.getOwnerName());
        borrow.setOwnerPhone(book.getOwnerPhone());
        borrow.setBorrowUserId(resident.getUserId());
        borrow.setBorrowResidentId(resident.getId());
        borrow.setBorrowName(resident.getRealName());
        borrow.setBorrowPhone(resident.getPhone());
        borrow.setBorrowBuilding(resident.getFullAddress());
        borrow.setBorrowStatus("1");
        borrow.setApplyTime(DateUtils.getNowDate());
        borrow.setCreateBy(SecurityUtils.getUsername());
        return borrowMapper.insertBorrow(borrow);
    }

    @Override
    public List<BookShareBorrow> selectMyBorrowList()
    {
        CommunityResident resident = residentService.getCurrentResident();
        BookShareBorrow query = new BookShareBorrow();
        query.setCommunityId(resident.getCommunityId());
        query.setBorrowUserId(SecurityUtils.getUserId());
        return borrowMapper.selectBorrowList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int lendBook(Long id)
    {
        BookShareBorrow borrow = getBorrowRequired(id);
        if (!SecurityUtils.getUserId().equals(borrow.getOwnerUserId()))
        {
            throw new ServiceException("只有书主可以确认借出");
        }
        if (!"1".equals(borrow.getBorrowStatus()))
        {
            throw new ServiceException("当前借阅记录状态不能确认借出");
        }
        BookShareBook book = getBookRequired(borrow.getBookId());
        if (!"1".equals(book.getBookStatus()))
        {
            throw new ServiceException("图书当前不可借出");
        }
        Date now = DateUtils.getNowDate();
        borrow.setBorrowStatus("2");
        borrow.setBorrowTime(now);
        borrow.setUpdateBy(SecurityUtils.getUsername());
        int rows = borrowMapper.updateBorrow(borrow);
        bookMapper.updateBookStatus(book.getId(), "2", SecurityUtils.getUsername());
        bookMapper.increaseBorrowCount(book.getId(), SecurityUtils.getUsername());
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int returnBook(Long id)
    {
        BookShareBorrow borrow = getBorrowRequired(id);
        if (!SecurityUtils.getUserId().equals(borrow.getOwnerUserId()))
        {
            throw new ServiceException("只有书主可以确认归还");
        }
        if (!"2".equals(borrow.getBorrowStatus()))
        {
            throw new ServiceException("当前借阅记录还未借出");
        }
        borrow.setBorrowStatus("3");
        borrow.setReturnTime(DateUtils.getNowDate());
        borrow.setUpdateBy(SecurityUtils.getUsername());
        int rows = borrowMapper.updateBorrow(borrow);
        bookMapper.updateBookStatus(borrow.getBookId(), "1", SecurityUtils.getUsername());
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int cancelBorrow(BookShareBorrow borrow)
    {
        BookShareBorrow dbBorrow = getBorrowRequired(borrow.getId());
        Long currentUserId = SecurityUtils.getUserId();
        if (!currentUserId.equals(dbBorrow.getBorrowUserId()) && !currentUserId.equals(dbBorrow.getOwnerUserId()))
        {
            throw new ServiceException("无权取消该借阅记录");
        }
        if (!"1".equals(dbBorrow.getBorrowStatus()))
        {
            throw new ServiceException("当前借阅状态不能取消");
        }
        dbBorrow.setBorrowStatus("4");
        dbBorrow.setCancelReason(borrow.getCancelReason());
        dbBorrow.setCancelTime(DateUtils.getNowDate());
        dbBorrow.setUpdateBy(SecurityUtils.getUsername());
        return borrowMapper.updateBorrow(dbBorrow);
    }

    @Override
    public List<BookShareBorrow> selectAdminBorrowList(BookShareBorrow query)
    {
        return borrowMapper.selectBorrowList(query);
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

    private BookShareBorrow getBorrowRequired(Long id)
    {
        BookShareBorrow borrow = borrowMapper.selectBorrowById(id);
        if (borrow == null)
        {
            throw new ServiceException("借阅记录不存在");
        }
        return borrow;
    }
}
