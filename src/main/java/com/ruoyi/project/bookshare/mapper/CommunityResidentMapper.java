package com.ruoyi.project.bookshare.mapper;

import com.ruoyi.project.bookshare.domain.CommunityResident;

public interface CommunityResidentMapper
{
    CommunityResident selectResidentByUserId(Long userId);

    int insertResident(CommunityResident resident);
}
