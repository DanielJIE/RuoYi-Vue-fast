package com.ruoyi.project.market.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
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
import com.ruoyi.project.market.domain.MarketCategory;
import com.ruoyi.project.market.service.IMarketCategoryService;

@RestController
@RequestMapping("/market/category")
public class MarketCategoryController extends BaseController
{
    @Autowired
    private IMarketCategoryService categoryService;

    @GetMapping("/list")
    public AjaxResult list()
    {
        List<MarketCategory> list = categoryService.selectEnabledCategoryList();
        return success(list);
    }

    @PreAuthorize("@ss.hasPermi('market:category:list')")
    @GetMapping("/admin/list")
    public TableDataInfo adminList(MarketCategory category)
    {
        startPage();
        List<MarketCategory> list = categoryService.selectAdminCategoryList(category);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('market:category:query')")
    @GetMapping("/admin/{id}")
    public AjaxResult adminDetail(@PathVariable Long id)
    {
        return success(categoryService.selectCategoryById(id));
    }

    @PreAuthorize("@ss.hasPermi('market:category:add')")
    @Log(title = "跳蚤分类", businessType = BusinessType.INSERT)
    @PostMapping("/admin")
    public AjaxResult add(@RequestBody MarketCategory category)
    {
        return toAjax(categoryService.insertCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('market:category:edit')")
    @Log(title = "跳蚤分类", businessType = BusinessType.UPDATE)
    @PutMapping("/admin")
    public AjaxResult edit(@RequestBody MarketCategory category)
    {
        return toAjax(categoryService.updateCategory(category));
    }

    @PreAuthorize("@ss.hasPermi('market:category:remove')")
    @Log(title = "跳蚤分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/admin/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(categoryService.deleteCategoryByIds(ids));
    }
}
