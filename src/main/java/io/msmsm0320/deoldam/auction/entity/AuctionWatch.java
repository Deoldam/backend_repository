package io.msmsm0320.deoldam.auction.entity;

import io.msmsm0320.deoldam.common.base.BaseEntity;
import io.msmsm0320.deoldam.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "auction_watch")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class AuctionWatch extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auction_id", nullable = false)
    private Auction auction;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
