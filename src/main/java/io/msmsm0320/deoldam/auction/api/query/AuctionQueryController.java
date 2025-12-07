package io.msmsm0320.deoldam.auction.api.query;

import io.msmsm0320.deoldam.auction.dto.AuctionBidListDataDto;
import io.msmsm0320.deoldam.auction.dto.AuctionBidListItemDto;
import io.msmsm0320.deoldam.auction.dto.AuctionDetailDto;
import io.msmsm0320.deoldam.auction.dto.AuctionDetailItemDto;
import io.msmsm0320.deoldam.auction.dto.AuctionDetailSellerDto;
import io.msmsm0320.deoldam.auction.dto.response.AuctionBidListResponse;
import io.msmsm0320.deoldam.auction.dto.response.AuctionCompletedResponse;
import io.msmsm0320.deoldam.auction.dto.response.AuctionDetailResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auctions")
public class AuctionQueryController {

    // 경매 상세 조회
    @GetMapping("/{auctionId}")
    public AuctionDetailResponse getAuctionDetail(@PathVariable Long auctionId) {
        AuctionDetailItemDto item = new AuctionDetailItemDto(
            123L,
            "포치타",
            "얘는 포치타에요! 체인의 악마에요",
            List.of("https://.../1.jpg", "https://.../2.jpg"),
            2,
            10L
        );

        AuctionDetailSellerDto seller = new AuctionDetailSellerDto(77L, "민서");

        AuctionDetailDto data = new AuctionDetailDto(
            101L,
            item,
            seller,
            "OPEN",
            300000L,
            355000L,
            520000L,
            5000L,
            "2025-11-10T12:00:00Z",
            "2025-11-12T12:00:00Z",
            12L,
            true,
            "2025-11-01T03:20:00Z",
            "2025-11-04T05:10:00Z"
        );

        return new AuctionDetailResponse("OK", data);
    }

    // 입찰 목록 조회 (커서 기반)
    @GetMapping("/{auctionId}/bids")
    public AuctionBidListResponse getBids(
        @PathVariable Long auctionId,
        @RequestParam(required = false) String cursor,
        @RequestParam(defaultValue = "20") int size
    ) {
        AuctionBidListItemDto bid1 = new AuctionBidListItemDto(
            901L,
            88L,
            360000L,
            "2025-11-04T05:11:00Z"
        );
        AuctionBidListItemDto bid2 = new AuctionBidListItemDto(
            900L,
            91L,
            355000L,
            "2025-11-04T05:09:30Z"
        );

        AuctionBidListDataDto data = new AuctionBidListDataDto(
            List.of(bid1, bid2),
            902L
        );

        return new AuctionBidListResponse("OK", data);
    }

    // 경매 완료(결제완료) 정보 조회
    @GetMapping("/{auctionId}/completed")
    public AuctionCompletedResponse getAuctionCompleted(@PathVariable Long auctionId) {
        return new AuctionCompletedResponse(
            1234L,
            123L,
            "예시 상품",
            "/uploads/img2.jpg",
            35000L,
            42000L,
            "2025-11-11T13:00:00.000Z"
        );
    }
}
