package io.msmsm0320.deoldam.common.event;

import java.time.LocalDateTime;

public class AuctionCreatedEvent implements DomainEvent {
    Long auctionId;
    Long sellerId;
    LocalDateTime occurredAt;

    @Override
    public String getAggregateType() {
        return "";
    }

    @Override
    public Long getAggregateId() {
        return 0L;
    }

    @Override
    public String getEventType() {
        return "";
    }

    @Override
    public LocalDateTime getOccurredAt() {
        return null;
    }
}
