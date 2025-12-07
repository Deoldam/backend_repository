package io.msmsm0320.deoldam.auction.entity;

import io.msmsm0320.deoldam.common.base.BaseEntity;
import io.msmsm0320.deoldam.category.entity.Category;
import io.msmsm0320.deoldam.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auction")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Auction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(name = "item_id")
    private Long itemId;

    @Column(nullable = false, length = 10)
    private String type;

    @Column(nullable = false)
    private Long startPrice;

    @Column
    private Long currentPrice;

    @Column(name = "least_price")
    private Long leastPrice;

    @Column(name = "buynow_price")
    private Long buyingPrice;

    @Column(name = "start_at")
    private LocalDateTime startAt;

    @Column(name = "end_at")
    private LocalDateTime endAt;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false)
    private Integer version;

    // 판매자
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User seller;

    // 카테고리
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
}
