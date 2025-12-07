package io.msmsm0320.deoldam.auction.entity.role;

public enum AuctionRole {
    READY, // 시작 전
    ONGOING, // 진행 중
    FINISHED, // 종료(낙찰 / 유찰)
    CANCELED // 취소
}
