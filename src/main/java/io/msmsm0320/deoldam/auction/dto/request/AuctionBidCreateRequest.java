package io.msmsm0320.deoldam.auction.dto.request;

import io.msmsm0320.deoldam.auction.dto.AuctionBidCreateDataDto;

public class AuctionBidCreateRequest {

    private AuctionBidCreateDataDto data;

    public AuctionBidCreateRequest() { }

    public AuctionBidCreateRequest(AuctionBidCreateDataDto data) {
        this.data = data;
    }

    public AuctionBidCreateDataDto getData() {
        return data;
    }
}
