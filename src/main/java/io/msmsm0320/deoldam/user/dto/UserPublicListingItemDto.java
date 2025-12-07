package io.msmsm0320.deoldam.user.dto;

import java.util.List;

public class UserPublicListingItemDto {

    private Long auctionId;
    private Long itemId;
    private String title;
    private String type;                // AUCTION, BUYNOW 등

    private Long startPrice;
    private Long currentPrice;
    private Long buynowPrice;
    private String currency;

    private Integer thumbnailImageIndex;
    private List<UserListingImageDto> images;

    private String startAt;
    private String endAt;

    private Long categoryId;
    private String categoryName;

    private Long viewCount;
    private Long bidCount;

    private String status;
    private String createdAt;

    public UserPublicListingItemDto() {
    }

    public UserPublicListingItemDto(Long auctionId,
        Long itemId,
        String title,
        String type,
        Long startPrice,
        Long currentPrice,
        Long buynowPrice,
        String currency,
        Integer thumbnailImageIndex,
        List<UserListingImageDto> images,
        String startAt,
        String endAt,
        Long categoryId,
        String categoryName,
        Long viewCount,
        Long bidCount,
        String status,
        String createdAt) {
        this.auctionId = auctionId;
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.buynowPrice = buynowPrice;
        this.currency = currency;
        this.thumbnailImageIndex = thumbnailImageIndex;
        this.images = images;
        this.startAt = startAt;
        this.endAt = endAt;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.viewCount = viewCount;
        this.bidCount = bidCount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getAuctionId() { return auctionId; }
    public Long getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public Long getStartPrice() { return startPrice; }
    public Long getCurrentPrice() { return currentPrice; }
    public Long getBuynowPrice() { return buynowPrice; }
    public String getCurrency() { return currency; }
    public Integer getThumbnailImageIndex() { return thumbnailImageIndex; }
    public List<UserListingImageDto> getImages() { return images; }
    public String getStartAt() { return startAt; }
    public String getEndAt() { return endAt; }
    public Long getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public Long getViewCount() { return viewCount; }
    public Long getBidCount() { return bidCount; }
    public String getStatus() { return status; }
    public String getCreatedAt() { return createdAt; }
}

