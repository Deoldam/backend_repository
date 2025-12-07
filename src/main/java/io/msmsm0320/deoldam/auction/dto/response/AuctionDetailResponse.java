package io.msmsm0320.deoldam.auction.dto.response;

import io.msmsm0320.deoldam.auction.dto.AuctionDetailDto;

public class AuctionDetailResponse {

    private String status;          // "OK"
    private AuctionDetailDto data;  // 실제 경매 데이터

    public AuctionDetailResponse() {
    }

    public AuctionDetailResponse(String status, AuctionDetailDto data) {
        this.status = status;
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public AuctionDetailDto getData() {
        return data;
    }
}

