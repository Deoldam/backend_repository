package io.msmsm0320.deoldam.common.event;

import io.msmsm0320.deoldam.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "outbox_event")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class OutboxEvent extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ex) "AUCTION", "BID"
    @Column(nullable = false, length = 50)
    private String aggregateType;

    // ex) auction_id
    @Column(nullable = false)
    private Long aggregateId;

    // ex) "AUCTION_CREATED"
    @Column(nullable = false, length = 100)
    private String eventType;

    // JSON payload
    @Lob
    @Column(nullable = false)
    private String payload;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OutboxStatus status;

    @Column(nullable = false)
    private LocalDateTime occurredAt;

    private LocalDateTime processedAt;

    public void markProcessed() {
        this.status = OutboxStatus.PROCESSED;
        this.processedAt = LocalDateTime.now();
    }

    public static OutboxEvent from(DomainEvent event, String payloadJson) {
        return OutboxEvent.builder()
            .aggregateType(event.getAggregateType())
            .aggregateId(event.getAggregateId())
            .eventType(event.getEventType())
            .payload(payloadJson)
            .status(OutboxStatus.PENDING)
            .occurredAt(event.getOccurredAt())
            .build();
    }
}
