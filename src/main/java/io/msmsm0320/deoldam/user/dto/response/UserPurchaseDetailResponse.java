package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserPurchaseCategoryDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseDetailUserDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseImageDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseShippingDto;
import java.util.List;

public class UserPurchaseDetailResponse {

    private Long auctionId;
    private Long itemId;
    private String title;
    private String type;
    private Long startPrice;
    private String currency;

    private List<UserPurchaseImageDto> images;

    private Integer thumbnailImageIndex;

    private UserPurchaseCategoryDto category;

    private UserPurchaseDetailUserDto userId;

    private String purchasedAt;

    private UserPurchaseShippingDto shipping;

    public UserPurchaseDetailResponse() {
    }

    public UserPurchaseDetailResponse(Long auctionId,
        Long itemId,
        String title,
        String type,
        Long startPrice,
        String currency,
        List<UserPurchaseImageDto> images,
        Integer thumbnailImageIndex,
        UserPurchaseCategoryDto category,
        UserPurchaseDetailUserDto userId,
        String purchasedAt,
        UserPurchaseShippingDto shipping) {
        this.auctionId = auctionId;
        this.itemId = itemId;
        this.title = title;
        this.type = type;
        this.startPrice = startPrice;
        this.currency = currency;
        this.images = images;
        this.thumbnailImageIndex = thumbnailImageIndex;
        this.category = category;
        this.userId = userId;
        this.purchasedAt = purchasedAt;
        this.shipping = shipping;
    }

    public Long getAuctionId() { return auctionId; }
    public Long getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public Long getStartPrice() { return startPrice; }
    public String getCurrency() { return currency; }
    public List<UserPurchaseImageDto> getImages() { return images; }
    public Integer getThumbnailImageIndex() { return thumbnailImageIndex; }
    public UserPurchaseCategoryDto getCategory() { return category; }
    public UserPurchaseDetailUserDto getUserId() { return userId; }
    public String getPurchasedAt() { return purchasedAt; }
    public UserPurchaseShippingDto getShipping() { return shipping; }
}

