package com.ruoyi.project.bookshare.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.PageUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.mapper.CommunityResidentMapper;
import com.ruoyi.project.bookshare.service.ICommunityResidentService;

@Service
public class CommunityResidentServiceImpl implements ICommunityResidentService
{
    @Autowired
    private CommunityResidentMapper residentMapper;

    @Override
    public CommunityResident getCurrentResident()
    {
        // The resident lookup should not inherit controller pagination state.
        PageUtils.clearPage();
        CommunityResident resident = residentMapper.selectResidentByUserId(SecurityUtils.getUserId());
        if (resident == null)
        {
            throw new ServiceException("当前账号还没有绑定小区住户信息");
        }
        if (!"1".equals(resident.getResidentStatus()))
        {
            throw new ServiceException("当前住户状态不可用，请先完成认证");
        }
        return resident;
    }
}
