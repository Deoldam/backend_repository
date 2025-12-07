package io.msmsm0320.deoldam.auction.dto;

public class AuctionDetailSellerDto {

    private Long userId;
    private String nickname;

    public AuctionDetailSellerDto() {
    }

    public AuctionDetailSellerDto(Long userId, String nickname) {
        this.userId = userId;
        this.nickname = nickname;
    }

    public Long getUserId() { return userId; }
    public String getNickname() { return nickname; }
}

