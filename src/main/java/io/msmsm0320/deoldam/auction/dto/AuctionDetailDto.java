package io.msmsm0320.deoldam.auction.dto;

public class AuctionDetailDto {

    private Long auctionId;

    private AuctionDetailItemDto item;      // item 정보
    private AuctionDetailSellerDto seller;  // seller 정보

    private String status;        // OPEN, CLOSED 등
    private Long startPrice;
    private Long currentPrice;
    private Long buyNowPrice;
    private Long leastPrice;

    private String startAt;       // ISO-8601
    private String endAt;         // ISO-8601

    private Long bidCount;
    private Boolean isWatching;

    private String createdAt;
    private String updatedAt;

    public AuctionDetailDto() {
    }

    public AuctionDetailDto(Long auctionId,
        AuctionDetailItemDto item,
        AuctionDetailSellerDto seller,
        String status,
        Long startPrice,
        Long currentPrice,
        Long buyNowPrice,
        Long leastPrice,
        String startAt,
        String endAt,
        Long bidCount,
        Boolean isWatching,
        String createdAt,
        String updatedAt) {
        this.auctionId = auctionId;
        this.item = item;
        this.seller = seller;
        this.status = status;
        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.buyNowPrice = buyNowPrice;
        this.leastPrice = leastPrice;
        this.startAt = startAt;
        this.endAt = endAt;
        this.bidCount = bidCount;
        this.isWatching = isWatching;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getAuctionId() { return auctionId; }
    public AuctionDetailItemDto getItem() { return item; }
    public AuctionDetailSellerDto getSeller() { return seller; }
    public String getStatus() { return status; }
    public Long getStartPrice() { return startPrice; }
    public Long getCurrentPrice() { return currentPrice; }
    public Long getBuyNowPrice() { return buyNowPrice; }
    public Long getLeastPrice() { return leastPrice; }
    public String getStartAt() { return startAt; }
    public String getEndAt() { return endAt; }
    public Long getBidCount() { return bidCount; }
    public Boolean getIsWatching() { return isWatching; }
    public String getCreatedAt() { return createdAt; }
    public String getUpdatedAt() { return updatedAt; }
}

