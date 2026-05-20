package com.ruoyi.project.bookshare.domain;

import com.ruoyi.framework.web.domain.BaseEntity;

public class CommunityResident extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long userId;

    private Long communityId;

    private String realName;

    private String phone;

    private String buildingNo;

    private String unitNo;

    private String roomNo;

    private String residentStatus;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getCommunityId()
    {
        return communityId;
    }

    public void setCommunityId(Long communityId)
    {
        this.communityId = communityId;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getBuildingNo()
    {
        return buildingNo;
    }

    public void setBuildingNo(String buildingNo)
    {
        this.buildingNo = buildingNo;
    }

    public String getUnitNo()
    {
        return unitNo;
    }

    public void setUnitNo(String unitNo)
    {
        this.unitNo = unitNo;
    }

    public String getRoomNo()
    {
        return roomNo;
    }

    public void setRoomNo(String roomNo)
    {
        this.roomNo = roomNo;
    }

    public String getResidentStatus()
    {
        return residentStatus;
    }

    public void setResidentStatus(String residentStatus)
    {
        this.residentStatus = residentStatus;
    }

    public String getFullAddress()
    {
        StringBuilder builder = new StringBuilder();
        if (buildingNo != null && !buildingNo.isEmpty())
        {
            builder.append(buildingNo);
        }
        if (unitNo != null && !unitNo.isEmpty())
        {
            if (builder.length() > 0)
            {
                builder.append("-");
            }
            builder.append(unitNo);
        }
        if (roomNo != null && !roomNo.isEmpty())
        {
            if (builder.length() > 0)
            {
                builder.append("-");
            }
            builder.append(roomNo);
        }
        return builder.toString();
    }
}
