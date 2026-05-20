package com.ruoyi.project.hometown.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.service.ICommunityResidentService;
import com.ruoyi.project.hometown.domain.HometownGoods;
import com.ruoyi.project.hometown.mapper.HometownGoodsMapper;
import com.ruoyi.project.hometown.service.IHometownGoodsService;

@Service
public class HometownGoodsServiceImpl implements IHometownGoodsService
{
    @Autowired
    private HometownGoodsMapper goodsMapper;

    @Autowired
    private ICommunityResidentService residentService;

    @Override
    public List<HometownGoods> selectGoodsList(HometownGoods query)
    {
        CommunityResident resident = residentService.getCurrentResident();
        query.setCommunityId(resident.getCommunityId());
        query.setDelFlag("0");
        if (StringUtils.isBlank(query.getStatus()))
        {
            query.setStatus("1");
        }
        return goodsMapper.selectGoodsList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public HometownGoods selectGoodsDetail(Long id)
    {
        CommunityResident resident = residentService.getCurrentResident();
        HometownGoods goods = getGoodsRequired(id);
        if (!resident.getCommunityId().equals(goods.getCommunityId()))
        {
            throw new ServiceException("不能查看其他小区的家乡好物");
        }
        goodsMapper.increaseViewCount(id, SecurityUtils.getUsername());
        goods.setViewCount(goods.getViewCount() == null ? 1 : goods.getViewCount() + 1);
        return goods;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertGoods(HometownGoods goods)
    {
        CommunityResident resident = residentService.getCurrentResident();
        validateGoods(goods);
        fillPublisherInfo(goods, resident);
        goods.setStatus(normalizeStatus(goods.getStatus(), "1"));
        goods.setViewCount(0);
        goods.setDelFlag("0");
        goods.setCreateBy(SecurityUtils.getUsername());
        return goodsMapper.insertGoods(goods);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateGoods(HometownGoods goods)
    {
        CommunityResident resident = residentService.getCurrentResident();
        HometownGoods dbGoods = getGoodsRequired(goods.getId());
        checkOwner(dbGoods);
        validateGoods(goods);
        goods.setCommunityId(dbGoods.getCommunityId());
        goods.setPublisherId(dbGoods.getPublisherId());
        goods.setPublisherName(dbGoods.getPublisherName());
        goods.setPublishTime(dbGoods.getPublishTime());
        goods.setStatus(dbGoods.getStatus());
        goods.setViewCount(dbGoods.getViewCount());
        goods.setDelFlag(dbGoods.getDelFlag());
        if (StringUtils.isBlank(goods.getBuildingNo()))
        {
            goods.setBuildingNo(resident.getBuildingNo());
        }
        if (StringUtils.isBlank(goods.getContactPhone()))
        {
            goods.setContactPhone(resident.getPhone());
        }
        goods.setUpdateBy(SecurityUtils.getUsername());
        return goodsMapper.updateGoods(goods);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteGoodsById(Long id)
    {
        HometownGoods goods = getGoodsRequired(id);
        checkOwner(goods);
        return goodsMapper.deleteGoodsById(id, SecurityUtils.getUsername());
    }

    @Override
    public List<HometownGoods> selectMyGoodsList(HometownGoods query)
    {
        CommunityResident resident = residentService.getCurrentResident();
        query.setCommunityId(resident.getCommunityId());
        query.setPublisherId(SecurityUtils.getUserId());
        query.setDelFlag("0");
        return goodsMapper.selectGoodsList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateMyGoodsStatus(HometownGoods goods)
    {
        HometownGoods dbGoods = getGoodsRequired(goods.getId());
        checkOwner(dbGoods);
        return goodsMapper.updateGoodsStatus(goods.getId(), normalizeStatus(goods.getStatus(), null), SecurityUtils.getUsername());
    }

    @Override
    public List<HometownGoods> selectAdminGoodsList(HometownGoods query)
    {
        if (StringUtils.isBlank(query.getDelFlag()))
        {
            query.setDelFlag("0");
        }
        return goodsMapper.selectGoodsList(query);
    }

    @Override
    public HometownGoods selectAdminGoodsDetail(Long id)
    {
        return getGoodsRequired(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int adminDeleteGoodsByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0)
        {
            throw new ServiceException("请选择要删除的好物");
        }
        int rows = 0;
        for (Long id : ids)
        {
            getGoodsRequired(id);
            rows += goodsMapper.deleteGoodsById(id, SecurityUtils.getUsername());
        }
        return rows;
    }

    private HometownGoods getGoodsRequired(Long id)
    {
        HometownGoods goods = goodsMapper.selectGoodsById(id);
        if (goods == null || "2".equals(goods.getDelFlag()))
        {
            throw new ServiceException("家乡好物不存在");
        }
        return goods;
    }

    private void fillPublisherInfo(HometownGoods goods, CommunityResident resident)
    {
        goods.setCommunityId(resident.getCommunityId());
        goods.setPublisherId(resident.getUserId());
        goods.setPublisherName(resident.getRealName());
        if (StringUtils.isBlank(goods.getBuildingNo()))
        {
            goods.setBuildingNo(resident.getBuildingNo());
        }
        if (StringUtils.isBlank(goods.getContactPhone()))
        {
            goods.setContactPhone(resident.getPhone());
        }
    }

    private void checkOwner(HometownGoods goods)
    {
        if (!SecurityUtils.getUserId().equals(goods.getPublisherId()))
        {
            throw new ServiceException("只能操作自己发布的家乡好物");
        }
    }

    private void validateGoods(HometownGoods goods)
    {
        if (StringUtils.isBlank(goods.getTitle()))
        {
            throw new ServiceException("标题不能为空");
        }
        if (goods.getCategoryId() == null)
        {
            throw new ServiceException("请选择分类");
        }
        if (goods.getPrice() == null || goods.getPrice().compareTo(BigDecimal.ZERO) < 0)
        {
            throw new ServiceException("价格不能小于0");
        }
        if (StringUtils.isBlank(goods.getContactPhone()))
        {
            throw new ServiceException("联系电话不能为空");
        }
        if (StringUtils.isBlank(goods.getPickupType()))
        {
            goods.setPickupType("1");
        }
        if (StringUtils.isBlank(goods.getConditionLevel()))
        {
            goods.setConditionLevel("1");
        }
        if (goods.getNegotiable() == null)
        {
            goods.setNegotiable(Boolean.FALSE);
        }
    }

    private String normalizeStatus(String status, String defaultStatus)
    {
        String target = StringUtils.isBlank(status) ? defaultStatus : status;
        if (!"0".equals(target) && !"1".equals(target) && !"2".equals(target) && !"3".equals(target))
        {
            throw new ServiceException("状态不合法");
        }
        return target;
    }
}
