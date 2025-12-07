package io.msmsm0320.deoldam.auction.dto.response;

import io.msmsm0320.deoldam.auction.dto.AuctionBidListDataDto;

public class AuctionBidListResponse {

    private String status;    // OK
    private AuctionBidListDataDto data;

    public AuctionBidListResponse() {
    }

    public AuctionBidListResponse(String status, AuctionBidListDataDto data) {
        this.status = status;
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public AuctionBidListDataDto getData() {
        return data;
    }
}
