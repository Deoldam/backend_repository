package io.msmsm0320.deoldam.auction.dto;

public class AuctionBidCreateDataDto {

    private Long amount;   // 필수: 입찰 금액

    public AuctionBidCreateDataDto() { }

    public AuctionBidCreateDataDto(Long amount) {
        this.amount = amount;
    }

    public Long getAmount() {
        return amount;
    }
}

