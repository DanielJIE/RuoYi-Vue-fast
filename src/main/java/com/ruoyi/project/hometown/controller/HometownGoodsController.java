package com.ruoyi.project.hometown.controller;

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
import com.ruoyi.project.hometown.domain.HometownGoods;
import com.ruoyi.project.hometown.service.IHometownGoodsService;

@RestController
@RequestMapping("/hometown/goods")
public class HometownGoodsController extends BaseController
{
    @Autowired
    private IHometownGoodsService goodsService;

    @GetMapping("/list")
    public TableDataInfo list(HometownGoods query)
    {
        startPage();
        List<HometownGoods> list = goodsService.selectGoodsList(query);
        return getDataTable(list);
    }

    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable Long id)
    {
        return success(goodsService.selectGoodsDetail(id));
    }

    @Log(title = "家乡好物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HometownGoods goods)
    {
        return toAjax(goodsService.insertGoods(goods));
    }

    @Log(title = "家乡好物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HometownGoods goods)
    {
        return toAjax(goodsService.updateGoods(goods));
    }

    @Log(title = "家乡好物", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id)
    {
        return toAjax(goodsService.deleteGoodsById(id));
    }

    @GetMapping("/my/list")
    public TableDataInfo myList(HometownGoods query)
    {
        startPage();
        return getDataTable(goodsService.selectMyGoodsList(query));
    }

    @Log(title = "家乡好物", businessType = BusinessType.UPDATE)
    @PutMapping("/status")
    public AjaxResult updateStatus(@RequestBody HometownGoods goods)
    {
        return toAjax(goodsService.updateMyGoodsStatus(goods));
    }

    @PreAuthorize("@ss.hasPermi('hometown:goods:list')")
    @GetMapping("/admin/list")
    public TableDataInfo adminList(HometownGoods query)
    {
        startPage();
        return getDataTable(goodsService.selectAdminGoodsList(query));
    }

    @PreAuthorize("@ss.hasPermi('hometown:goods:query')")
    @GetMapping("/admin/{id}")
    public AjaxResult adminDetail(@PathVariable Long id)
    {
        return success(goodsService.selectAdminGoodsDetail(id));
    }

    @PreAuthorize("@ss.hasPermi('hometown:goods:remove')")
    @Log(title = "家乡好物管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/admin/{ids}")
    public AjaxResult adminRemove(@PathVariable Long[] ids)
    {
        return toAjax(goodsService.adminDeleteGoodsByIds(ids));
    }
}
