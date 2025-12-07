package io.msmsm0320.deoldam.auction.dto;

public class AuctionBidListItemDto {

    private Long bidId;
    private Long userId;
    private Long amount;
    private String createdAt;

    public AuctionBidListItemDto() {
    }

    public AuctionBidListItemDto(Long bidId,
        Long userId,
        Long amount,
        String createdAt) {
        this.bidId = bidId;
        this.userId = userId;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public Long getBidId() {
        return bidId;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getAmount() {
        return amount;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
