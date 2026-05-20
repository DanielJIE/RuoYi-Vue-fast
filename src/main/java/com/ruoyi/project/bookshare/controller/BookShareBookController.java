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
import com.ruoyi.project.bookshare.domain.BookShareBook;
import com.ruoyi.project.bookshare.domain.BookShareCategory;
import com.ruoyi.project.bookshare.service.IBookShareBookService;
import com.ruoyi.project.bookshare.service.IBookShareCategoryService;

@RestController
@RequestMapping("/book/share")
public class BookShareBookController extends BaseController
{
    @Autowired
    private IBookShareBookService bookService;

    @Autowired
    private IBookShareCategoryService categoryService;

    @GetMapping("/category/list")
    public AjaxResult categoryList()
    {
        List<BookShareCategory> list = categoryService.selectEnabledCategoryList();
        return success(list);
    }

    @GetMapping("/list")
    public TableDataInfo list(BookShareBook query)
    {
        startPage();
        List<BookShareBook> list = bookService.selectBookList(query);
        return getDataTable(list);
    }

    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable Long id)
    {
        return success(bookService.selectBookDetail(id));
    }

    @Log(title = "图书共享", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BookShareBook book)
    {
        return toAjax(bookService.insertBook(book));
    }

    @Log(title = "图书共享", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BookShareBook book)
    {
        return toAjax(bookService.updateBook(book));
    }

    @Log(title = "图书共享", businessType = BusinessType.UPDATE)
    @PutMapping("/offShelf/{id}")
    public AjaxResult offShelf(@PathVariable Long id)
    {
        return toAjax(bookService.offShelfBook(id));
    }

    @GetMapping("/myBooks")
    public AjaxResult myBooks()
    {
        return success(bookService.selectMyBookList());
    }

    @PreAuthorize("@ss.hasPermi('book:share:list')")
    @GetMapping("/admin/list")
    public TableDataInfo adminList(BookShareBook query)
    {
        startPage();
        List<BookShareBook> list = bookService.selectAdminBookList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('book:share:edit')")
    @Log(title = "图书共享管理", businessType = BusinessType.UPDATE)
    @PutMapping("/admin/offShelf/{id}")
    public AjaxResult adminOffShelf(@PathVariable Long id)
    {
        return toAjax(bookService.adminOffShelfBook(id));
    }
}
