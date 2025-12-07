package io.msmsm0320.deoldam.auction.dto.response;

public class AuctionCompletedResponse {

    private Long orderId;
    private Long productId;
    private String productTitle;
    private String thumbnailImage;
    private Long startPrice;
    private Long paidAmount;
    private String paidAt;

    public AuctionCompletedResponse() {
    }

    public AuctionCompletedResponse(Long orderId,
        Long productId,
        String productTitle,
        String thumbnailImage,
        Long startPrice,
        Long paidAmount,
        String paidAt) {
        this.orderId = orderId;
        this.productId = productId;
        this.productTitle = productTitle;
        this.thumbnailImage = thumbnailImage;
        this.startPrice = startPrice;
        this.paidAmount = paidAmount;
        this.paidAt = paidAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public String getThumbnailImage() {
        return thumbnailImage;
    }

    public Long getStartPrice() {
        return startPrice;
    }

    public Long getPaidAmount() {
        return paidAmount;
    }

    public String getPaidAt() {
        return paidAt;
    }
}

