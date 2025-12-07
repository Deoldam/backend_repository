package io.msmsm0320.deoldam.auction.dto.response;

public class AuctionWatchResponse {

    private String status;   // "OK"

    public AuctionWatchResponse() {
    }

    public AuctionWatchResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
