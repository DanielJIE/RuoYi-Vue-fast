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
import com.ruoyi.project.market.domain.MarketGoods;
import com.ruoyi.project.market.service.IMarketGoodsService;

@RestController
@RequestMapping("/market/goods")
public class MarketGoodsController extends BaseController
{
    @Autowired
    private IMarketGoodsService goodsService;

    @GetMapping("/list")
    public TableDataInfo list(MarketGoods query)
    {
        startPage();
        List<MarketGoods> list = goodsService.selectGoodsList(query);
        return getDataTable(list);
    }

    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable Long id)
    {
        return success(goodsService.selectGoodsDetail(id));
    }

    @Log(title = "跳蚤商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MarketGoods goods)
    {
        return toAjax(goodsService.insertGoods(goods));
    }

    @Log(title = "跳蚤商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MarketGoods goods)
    {
        return toAjax(goodsService.updateGoods(goods));
    }

    @Log(title = "跳蚤商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id)
    {
        return toAjax(goodsService.deleteGoodsById(id));
    }

    @GetMapping("/my/list")
    public TableDataInfo myList(MarketGoods query)
    {
        startPage();
        List<MarketGoods> list = goodsService.selectMyGoodsList(query);
        return getDataTable(list);
    }

    @Log(title = "跳蚤商品", businessType = BusinessType.UPDATE)
    @PutMapping("/status")
    public AjaxResult updateStatus(@RequestBody MarketGoods goods)
    {
        return toAjax(goodsService.updateMyGoodsStatus(goods));
    }

    @PreAuthorize("@ss.hasPermi('market:goods:list')")
    @GetMapping("/admin/list")
    public TableDataInfo adminList(MarketGoods query)
    {
        startPage();
        List<MarketGoods> list = goodsService.selectAdminGoodsList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('market:goods:query')")
    @GetMapping("/admin/{id}")
    public AjaxResult adminDetail(@PathVariable Long id)
    {
        return success(goodsService.selectAdminGoodsDetail(id));
    }

    @PreAuthorize("@ss.hasPermi('market:goods:remove')")
    @Log(title = "跳蚤商品管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/admin/{ids}")
    public AjaxResult adminRemove(@PathVariable Long[] ids)
    {
        return toAjax(goodsService.adminDeleteGoodsByIds(ids));
    }
}
