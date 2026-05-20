package com.ruoyi.project.bookshare.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.framework.web.page.TableDataInfo;
import com.ruoyi.project.bookshare.domain.BookShareBorrow;
import com.ruoyi.project.bookshare.service.IBookShareBorrowService;

@RestController
@RequestMapping("/book/borrow")
public class BookShareBorrowController extends BaseController
{
    @Autowired
    private IBookShareBorrowService borrowService;

    @Log(title = "图书借阅", businessType = BusinessType.INSERT)
    @PostMapping("/apply")
    public AjaxResult apply(@RequestBody BookShareBorrow borrow)
    {
        return toAjax(borrowService.applyBorrow(borrow));
    }

    @GetMapping("/myList")
    public AjaxResult myList()
    {
        return success(borrowService.selectMyBorrowList());
    }

    @Log(title = "图书借阅", businessType = BusinessType.UPDATE)
    @PutMapping("/lend/{id}")
    public AjaxResult lend(@PathVariable Long id)
    {
        return toAjax(borrowService.lendBook(id));
    }

    @Log(title = "图书借阅", businessType = BusinessType.UPDATE)
    @PutMapping("/return/{id}")
    public AjaxResult returnBook(@PathVariable Long id)
    {
        return toAjax(borrowService.returnBook(id));
    }

    @Log(title = "图书借阅", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel/{id}")
    public AjaxResult cancel(@PathVariable Long id, @RequestBody(required = false) BookShareBorrow borrow)
    {
        BookShareBorrow cancelBorrow = borrow == null ? new BookShareBorrow() : borrow;
        cancelBorrow.setId(id);
        return toAjax(borrowService.cancelBorrow(cancelBorrow));
    }

    @PreAuthorize("@ss.hasPermi('book:borrow:list')")
    @GetMapping("/admin/list")
    public TableDataInfo adminList(BookShareBorrow query)
    {
        startPage();
        List<BookShareBorrow> list = borrowService.selectAdminBorrowList(query);
        return getDataTable(list);
    }
}
