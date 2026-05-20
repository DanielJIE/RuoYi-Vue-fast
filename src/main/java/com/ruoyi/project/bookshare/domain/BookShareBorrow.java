package com.ruoyi.project.bookshare.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.framework.web.domain.BaseEntity;

public class BookShareBorrow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long communityId;

    private Long bookId;

    private String bookName;

    private Long ownerUserId;

    private String ownerName;

    private String ownerPhone;

    private Long borrowUserId;

    private Long borrowResidentId;

    private String borrowName;

    private String borrowPhone;

    private String borrowBuilding;

    private String borrowRemark;

    private String borrowStatus;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date borrowTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date returnTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date cancelTime;

    private String cancelReason;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getCommunityId()
    {
        return communityId;
    }

    public void setCommunityId(Long communityId)
    {
        this.communityId = communityId;
    }

    public Long getBookId()
    {
        return bookId;
    }

    public void setBookId(Long bookId)
    {
        this.bookId = bookId;
    }

    public String getBookName()
    {
        return bookName;
    }

    public void setBookName(String bookName)
    {
        this.bookName = bookName;
    }

    public Long getOwnerUserId()
    {
        return ownerUserId;
    }

    public void setOwnerUserId(Long ownerUserId)
    {
        this.ownerUserId = ownerUserId;
    }

    public String getOwnerName()
    {
        return ownerName;
    }

    public void setOwnerName(String ownerName)
    {
        this.ownerName = ownerName;
    }

    public String getOwnerPhone()
    {
        return ownerPhone;
    }

    public void setOwnerPhone(String ownerPhone)
    {
        this.ownerPhone = ownerPhone;
    }

    public Long getBorrowUserId()
    {
        return borrowUserId;
    }

    public void setBorrowUserId(Long borrowUserId)
    {
        this.borrowUserId = borrowUserId;
    }

    public Long getBorrowResidentId()
    {
        return borrowResidentId;
    }

    public void setBorrowResidentId(Long borrowResidentId)
    {
        this.borrowResidentId = borrowResidentId;
    }

    public String getBorrowName()
    {
        return borrowName;
    }

    public void setBorrowName(String borrowName)
    {
        this.borrowName = borrowName;
    }

    public String getBorrowPhone()
    {
        return borrowPhone;
    }

    public void setBorrowPhone(String borrowPhone)
    {
        this.borrowPhone = borrowPhone;
    }

    public String getBorrowBuilding()
    {
        return borrowBuilding;
    }

    public void setBorrowBuilding(String borrowBuilding)
    {
        this.borrowBuilding = borrowBuilding;
    }

    public String getBorrowRemark()
    {
        return borrowRemark;
    }

    public void setBorrowRemark(String borrowRemark)
    {
        this.borrowRemark = borrowRemark;
    }

    public String getBorrowStatus()
    {
        return borrowStatus;
    }

    public void setBorrowStatus(String borrowStatus)
    {
        this.borrowStatus = borrowStatus;
    }

    public Date getApplyTime()
    {
        return applyTime;
    }

    public void setApplyTime(Date applyTime)
    {
        this.applyTime = applyTime;
    }

    public Date getBorrowTime()
    {
        return borrowTime;
    }

    public void setBorrowTime(Date borrowTime)
    {
        this.borrowTime = borrowTime;
    }

    public Date getReturnTime()
    {
        return returnTime;
    }

    public void setReturnTime(Date returnTime)
    {
        this.returnTime = returnTime;
    }

    public Date getCancelTime()
    {
        return cancelTime;
    }

    public void setCancelTime(Date cancelTime)
    {
        this.cancelTime = cancelTime;
    }

    public String getCancelReason()
    {
        return cancelReason;
    }

    public void setCancelReason(String cancelReason)
    {
        this.cancelReason = cancelReason;
    }
}
