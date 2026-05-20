package com.ruoyi.project.bookshare.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.mapper.CommunityResidentMapper;
import com.ruoyi.project.bookshare.service.ICommunityResidentWriteService;

@Service
public class CommunityResidentWriteServiceImpl implements ICommunityResidentWriteService
{
    @Autowired
    private CommunityResidentMapper residentMapper;

    @Override
    public int insertResident(CommunityResident resident)
    {
        if (resident.getUserId() == null)
        {
            throw new ServiceException("用户ID不能为空");
        }
        if (resident.getCommunityId() == null)
        {
            throw new ServiceException("小区ID不能为空");
        }
        if (StringUtils.isEmpty(resident.getRealName()))
        {
            throw new ServiceException("真实姓名不能为空");
        }
        if (StringUtils.isEmpty(resident.getPhone()))
        {
            throw new ServiceException("手机号不能为空");
        }
        return residentMapper.insertResident(resident);
    }
}
