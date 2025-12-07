package io.msmsm0320.deoldam.common.event;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class BidPlacedEvent implements DomainEvent {

    Long auctionId;
    Long bidderId;
    Long amount;
    LocalDateTime occurredAt;

    @Override
    public String getAggregateType() {
        return "AUCTION";
    }

    @Override
    public Long getAggregateId() {
        return auctionId;
    }

    @Override
    public String getEventType() {
        return "BID_PLACED";
    }

    @Override
    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public static BidPlacedEvent of(Long auctionId, Long bidderId, Long amount) {
        return new BidPlacedEvent(auctionId, bidderId, amount, LocalDateTime.now());
    }
}
