package io.msmsm0320.deoldam.user.dto;

import java.util.List;

public class UserPurchaseItemDto {

    private Long auctionId;
    private Long itemId;
    private String title;
    private String type;
    private Long startPrice;
    private Long finalPrice;
    private Long buynowPrice;
    private Long leastPrice;
    private String currency;
    private Long thumbnaiimageid;

    private List<UserPurchaseImageDto> images;

    private String startAt;
    private String endAt;
    private String purchasedAt;

    private UserPurchaseUserDto userId;

    private Long categoryId;
    private String status;

    public UserPurchaseItemDto() {}

    public UserPurchaseItemDto(Long auctionId, Long itemId, String title, String type,
        Long startPrice, Long finalPrice, Long buynowPrice,
        Long leastPrice, String currency, Long thumbnaiimageid,
        List<UserPurchaseImageDto> images,
        String startAt, String endAt, String purchasedAt,
        UserPurchaseUserDto userId,
        Long categoryId, String status) {
        this.auctionId = auctionId;
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.startPrice = startPrice;
        this.finalPrice = finalPrice;
        this.buynowPrice = buynowPrice;
        this.leastPrice = leastPrice;
        this.currency = currency;
        this.thumbnaiimageid = thumbnaiimageid;
        this.images = images;
        this.startAt = startAt;
        this.endAt = endAt;
        this.purchasedAt = purchasedAt;
        this.userId = userId;
        this.categoryId = categoryId;
        this.status = status;
    }

    public Long getAuctionId() { return auctionId; }
    public Long getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public Long getStartPrice() { return startPrice; }
    public Long getFinalPrice() { return finalPrice; }
    public Long getBuynowPrice() { return buynowPrice; }
    public Long getLeastPrice() { return leastPrice; }
    public String getCurrency() { return currency; }
    public Long getThumbnaiimageid() { return thumbnaiimageid; }
    public List<UserPurchaseImageDto> getImages() { return images; }
    public String getStartAt() { return startAt; }
    public String getEndAt() { return endAt; }
    public String getPurchasedAt() { return purchasedAt; }
    public UserPurchaseUserDto getUserId() { return userId; }
    public Long getCategoryId() { return categoryId; }
    public String getStatus() { return status; }
}

