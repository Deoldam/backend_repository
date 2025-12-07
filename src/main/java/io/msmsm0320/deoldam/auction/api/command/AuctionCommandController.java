package io.msmsm0320.deoldam.auction.api.command;

import io.msmsm0320.deoldam.auction.dto.AuctionUnwatchResponse;
import io.msmsm0320.deoldam.auction.dto.request.AuctionBidCreateRequest;
import io.msmsm0320.deoldam.auction.dto.response.AuctionBidCreateResponse;
import io.msmsm0320.deoldam.auction.dto.response.AuctionBuyNowResponse;
import io.msmsm0320.deoldam.auction.dto.response.AuctionWatchResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auctions")
public class AuctionCommandController {

    // 입찰 생성
    @PostMapping("/{auctionId}/bids")
    public AuctionBidCreateResponse createBid(
        @PathVariable Long auctionId,
        @RequestBody AuctionBidCreateRequest request
    ) {
        // TODO: 실제 입찰 검증은 나중에
        return new AuctionBidCreateResponse("OK_CREATED");
    }

    // 관심등록 (watch)
    @PostMapping("/{auctionId}/watch")
    public AuctionWatchResponse watchAuction(@PathVariable Long auctionId) {
        return new AuctionWatchResponse("OK");
    }

    // 관심해제 (unwatch) - 메서드는 DELETE로 가정
    @DeleteMapping("/{auctionId}/watch")
    public AuctionUnwatchResponse unwatchAuction(@PathVariable Long auctionId) {
        return new AuctionUnwatchResponse();
    }

    // 즉시 구매
    @PostMapping("/{auctionId}/buy-now")
    public AuctionBuyNowResponse buyNow(@PathVariable Long auctionId) {
        return new AuctionBuyNowResponse("OK");
    }
}

