package io.msmsm0320.deoldam.auction.dto;

import java.util.List;

public class AuctionBidListDataDto {

    private List<AuctionBidListItemDto> items;
    private Long nextCursor;

    public AuctionBidListDataDto() {
    }

    public AuctionBidListDataDto(List<AuctionBidListItemDto> items,
        Long nextCursor) {
        this.items = items;
        this.nextCursor = nextCursor;
    }

    public List<AuctionBidListItemDto> getItems() {
        return items;
    }

    public Long getNextCursor() {
        return nextCursor;
    }
}

