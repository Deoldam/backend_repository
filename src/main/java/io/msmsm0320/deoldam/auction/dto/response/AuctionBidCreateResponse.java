package io.msmsm0320.deoldam.auction.dto.response;

public class AuctionBidCreateResponse {

    private String status;   // "OK_CREATED"

    public AuctionBidCreateResponse() { }

    public AuctionBidCreateResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}

