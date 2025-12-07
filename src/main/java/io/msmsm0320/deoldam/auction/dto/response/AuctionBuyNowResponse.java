package io.msmsm0320.deoldam.auction.dto.response;

public class AuctionBuyNowResponse {

    private String status;   // "OK"

    public AuctionBuyNowResponse() {
    }

    public AuctionBuyNowResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
