package io.msmsm0320.deoldam.user.api.query;

import io.msmsm0320.deoldam.user.dto.UserListingImageDto;
import io.msmsm0320.deoldam.user.dto.UserListingItemDto;
import io.msmsm0320.deoldam.user.dto.UserListingSummaryDto;
import io.msmsm0320.deoldam.user.dto.UserPublicListingItemDto;
import io.msmsm0320.deoldam.user.dto.UserPublicListingSummaryDto;
import io.msmsm0320.deoldam.user.dto.UserPublicListingUserDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseCategoryDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseDetailUserDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseImageDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseItemDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseShippingDto;
import io.msmsm0320.deoldam.user.dto.UserPurchaseUserDto;
import io.msmsm0320.deoldam.user.dto.response.UserListingListResponse;
import io.msmsm0320.deoldam.user.dto.response.UserMeResponse;
import io.msmsm0320.deoldam.user.dto.response.UserPointSummaryResponse;
import io.msmsm0320.deoldam.user.dto.response.UserPublicListingListResponse;
import io.msmsm0320.deoldam.user.dto.response.UserPurchaseDetailResponse;
import io.msmsm0320.deoldam.user.dto.response.UserPurchaseListResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserQueryController {

    // /api/v1/users/me
    @GetMapping("/me")
    public UserMeResponse getMe() {
        return new UserMeResponse(
            1L,
            "user@example.com",
            "문창주",
            "문차차",
            "010-1234-5678",
            "USER",
            85,
            12000,
            "ACTIVE",
            "2025-11-12T09:00:00Z",
            "2025-11-12T09:00:00Z"
        );
    }

    // /api/v1/users/me/point/summary
    @GetMapping("/me/point/summary")
    public UserPointSummaryResponse getPointSummary() {
        return new UserPointSummaryResponse(
            21100L,
            21100L,
            0L,
            "2025-11-12T09:00:00Z"
        );
    }

    // /api/v1/users/me/purchases
    @GetMapping("/me/purchases")
    public UserPurchaseListResponse getMyPurchases(
        @RequestParam(required = false) String cursor,
        @RequestParam(defaultValue = "20") int limit
    ) {
        UserPurchaseUserDto seller = new UserPurchaseUserDto(55L, "시계장인");
        List<UserPurchaseImageDto> images = List.of(
            new UserPurchaseImageDto(8L, "/uploads/img1.jpg", 0),
            new UserPurchaseImageDto(9L, "/uploads/img2.jpg", 1),
            new UserPurchaseImageDto(10L, "/uploads/img3.jpg", 2)
        );

        UserPurchaseItemDto item = new UserPurchaseItemDto(
            12031L,
            9872L,
            "빈티지 손목시계",
            "AUCTION",
            25000L,
            32000L,
            50000L,
            30000L,
            "KRW",
            1L,
            images,
            "2025-11-10T09:00:00Z",
            "2025-11-12T08:48:00Z",
            "2025-11-12T08:48:00Z",
            seller,
            3L,
            "COMPLETED"
        );

        return new UserPurchaseListResponse(
            List.of(item),
            "eyJpZCI6MTE5ODgsInQiOiIyMDI1LTExLTEyVDAwOjEwOjAwWiJ9"
        );
    }

    // /api/v1/users/me/purchases/{purchase_id}
    @GetMapping("/me/purchases/{purchaseId}")
    public UserPurchaseDetailResponse getPurchaseDetail(@PathVariable("purchaseId") Long purchaseId) {

        List<UserPurchaseImageDto> images = List.of(
            new UserPurchaseImageDto(8L, "/uploads/img1.jpg", 0),
            new UserPurchaseImageDto(9L, "/uploads/img2.jpg", 1),
            new UserPurchaseImageDto(10L, "/uploads/img3.jpg", 2)
        );

        UserPurchaseCategoryDto category = new UserPurchaseCategoryDto(2L, "시계/쥬얼리");

        UserPurchaseDetailUserDto seller = new UserPurchaseDetailUserDto(
            55L,
            "시계장인",
            "/uploads/profile/55.jpg",
            4.8,
            127
        );

        UserPurchaseShippingDto shipping = new UserPurchaseShippingDto(
            "DELIVERED",
            "KR1234567890",
            "CJ",
            "2025-11-12T12:05:00Z"
        );

        return new UserPurchaseDetailResponse(
            12031L,
            9872L,
            "빈티지 손목시계",
            "AUCTION",
            32000L,
            "KRW",
            images,
            1,
            category,
            seller,
            "2025-11-12T08:48:00Z",
            shipping
        );
    }

    // /api/v1/users/me/listings
    @GetMapping("/me/listings")
    public UserListingListResponse getMyListings(
        @RequestParam(required = false) String cursor,
        @RequestParam(defaultValue = "20") int limit,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String sort
    ) {

        List<UserListingImageDto> images = List.of(
            new UserListingImageDto(8L, "/uploads/img1.jpg", 0),
            new UserListingImageDto(9L, "/uploads/img2.jpg", 1),
            new UserListingImageDto(10L, "/uploads/img3.jpg", 2)
        );

        UserListingItemDto item = new UserListingItemDto(
            12031L,
            9872L,
            "빈티지 손목시계",
            "AUCTION",
            "ONGOING",
            10000L,
            32000L,
            50000L,
            30000L,
            "KRW",
            1,
            images,
            "2025-11-10T09:00:00Z",
            "2025-11-12T08:48:00Z",
            3L,
            "시계/쥬얼리",
            245L,
            12L,
            88L,
            "시계수집가",
            "2025-11-10T08:30:00Z",
            "2025-11-12T08:48:00Z"
        );

        UserListingSummaryDto summary = new UserListingSummaryDto(
            5L, 23L, 2L, 1L
        );

        return new UserListingListResponse(
            List.of(item),
            summary,
            "eyJpZCI6NzI2NiwidCI6IjIwMjUtMTEtMTJUMDA6MTA6MDBaIn0"
        );
    }

    // /api/v1/users/{userId}/listings
    @GetMapping("/{userId}/listings")
    public UserPublicListingListResponse getUserListings(
        @PathVariable Long userId,
        @RequestParam(required = false) String cursor,
        @RequestParam(defaultValue = "20") int limit,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String sort
    ) {
        UserPublicListingUserDto user = new UserPublicListingUserDto(55L, "시계장인");

        List<UserListingImageDto> images = List.of(
            new UserListingImageDto(8L, "/uploads/img1.jpg", 0),
            new UserListingImageDto(9L, "/uploads/img2.jpg", 1),
            new UserListingImageDto(10L, "/uploads/img3.jpg", 2)
        );

        UserPublicListingItemDto item = new UserPublicListingItemDto(
            12031L,
            9872L,
            "빈티지 손목시계",
            "AUCTION",
            25000L,
            32000L,
            50000L,
            "KRW",
            1,
            images,
            "2025-11-10T09:00:00Z",
            "2025-11-12T08:48:00Z",
            3L,
            "시계/쥬얼리",
            245L,
            12L,
            "COMPLETED",
            "2025-11-10T08:30:00Z"
        );

        UserPublicListingSummaryDto summary = new UserPublicListingSummaryDto(
            5L,
            23L,
            92.0
        );

        return new UserPublicListingListResponse(
            user,
            List.of(item),
            summary,
            "eyJpZCI6MTE4NTAsInQiOiIyMDI1LTExLTExVDIwOjAwOjAwWiJ9"
        );
    }
}
