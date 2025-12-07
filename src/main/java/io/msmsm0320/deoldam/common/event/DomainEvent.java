package io.msmsm0320.deoldam.common.event;

import java.time.LocalDateTime;

public interface DomainEvent {
    String getAggregateType();
    Long getAggregateId();
    String getEventType();
    LocalDateTime getOccurredAt();
}
