package com.ruoyi.project.bookshare.domain;

import com.ruoyi.framework.web.domain.BaseEntity;

public class BookShareBook extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long communityId;

    private Long ownerUserId;

    private Long ownerResidentId;

    private String ownerName;

    private String ownerPhone;

    private String ownerBuilding;

    private Long categoryId;

    private String categoryName;

    private String bookName;

    private String author;

    private String coverUrl;

    private String bookDesc;

    private String shareNote;

    private String bookStatus;

    private Integer borrowCount;

    private String isDeleted;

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

    public Long getOwnerUserId()
    {
        return ownerUserId;
    }

    public void setOwnerUserId(Long ownerUserId)
    {
        this.ownerUserId = ownerUserId;
    }

    public Long getOwnerResidentId()
    {
        return ownerResidentId;
    }

    public void setOwnerResidentId(Long ownerResidentId)
    {
        this.ownerResidentId = ownerResidentId;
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

    public String getOwnerBuilding()
    {
        return ownerBuilding;
    }

    public void setOwnerBuilding(String ownerBuilding)
    {
        this.ownerBuilding = ownerBuilding;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    public String getBookName()
    {
        return bookName;
    }

    public void setBookName(String bookName)
    {
        this.bookName = bookName;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public String getCoverUrl()
    {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl)
    {
        this.coverUrl = coverUrl;
    }

    public String getBookDesc()
    {
        return bookDesc;
    }

    public void setBookDesc(String bookDesc)
    {
        this.bookDesc = bookDesc;
    }

    public String getShareNote()
    {
        return shareNote;
    }

    public void setShareNote(String shareNote)
    {
        this.shareNote = shareNote;
    }

    public String getBookStatus()
    {
        return bookStatus;
    }

    public void setBookStatus(String bookStatus)
    {
        this.bookStatus = bookStatus;
    }

    public Integer getBorrowCount()
    {
        return borrowCount;
    }

    public void setBorrowCount(Integer borrowCount)
    {
        this.borrowCount = borrowCount;
    }

    public String getIsDeleted()
    {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted)
    {
        this.isDeleted = isDeleted;
    }
}
