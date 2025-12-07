package io.msmsm0320.deoldam.user.dto;

import java.util.List;

public class UserListingItemDto {

    private Long auctionId;
    private Long itemId;
    private String title;
    private String type;                // AUCTION, BUYNOW 등
    private String status;              // ONGOING, COMPLETED, FAILED, ACTIVE 등

    private Long startPrice;            // start_price
    private Long currentPrice;          // current_price
    private Long buynowPrice;           // buynow_price (nullable)
    private Long leastPrice;            // least_price (nullable)

    private String currency;            // KRW 등

    private Integer thumbnailImageIndex;

    private List<UserListingImageDto> images;

    private String startAt;             // ISO-8601 string
    private String endAt;               // ISO-8601 string

    private Long categoryId;
    private String categoryName;

    private Long viewCount;
    private Long bidCount;

    private Long winnerId;              // nullable
    private String winnerNickname;      // nullable

    private String createdAt;
    private String updatedAt;

    public UserListingItemDto() {
    }

    public UserListingItemDto(Long auctionId,
        Long itemId,
        String title,
        String type,
        String status,
        Long startPrice,
        Long currentPrice,
        Long buynowPrice,
        Long leastPrice,
        String currency,
        Integer thumbnailImageIndex,
        List<UserListingImageDto> images,
        String startAt,
        String endAt,
        Long categoryId,
        String categoryName,
        Long viewCount,
        Long bidCount,
        Long winnerId,
        String winnerNickname,
        String createdAt,
        String updatedAt) {
        this.auctionId = auctionId;
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.status = status;
        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.buynowPrice = buynowPrice;
        this.leastPrice = leastPrice;
        this.currency = currency;
        this.thumbnailImageIndex = thumbnailImageIndex;
        this.images = images;
        this.startAt = startAt;
        this.endAt = endAt;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.viewCount = viewCount;
        this.bidCount = bidCount;
        this.winnerId = winnerId;
        this.winnerNickname = winnerNickname;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getAuctionId() { return auctionId; }
    public Long getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    public Long getStartPrice() { return startPrice; }
    public Long getCurrentPrice() { return currentPrice; }
    public Long getBuynowPrice() { return buynowPrice; }
    public Long getLeastPrice() { return leastPrice; }
    public String getCurrency() { return currency; }
    public Integer getThumbnailImageIndex() { return thumbnailImageIndex; }
    public List<UserListingImageDto> getImages() { return images; }
    public String getStartAt() { return startAt; }
    public String getEndAt() { return endAt; }
    public Long getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public Long getViewCount() { return viewCount; }
    public Long getBidCount() { return bidCount; }
    public Long getWinnerId() { return winnerId; }
    public String getWinnerNickname() { return winnerNickname; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }
}

