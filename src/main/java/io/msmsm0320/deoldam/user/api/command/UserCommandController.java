package io.msmsm0320.deoldam.user.api.command;

import io.msmsm0320.deoldam.user.dto.UserProductImageDto;
import io.msmsm0320.deoldam.user.dto.request.UserPointDepositRequest;
import io.msmsm0320.deoldam.user.dto.request.UserPointWithdrawalRequest;
import io.msmsm0320.deoldam.user.dto.request.UserProductCreateRequest;
import io.msmsm0320.deoldam.user.dto.request.UserProductThumbnailUpdateRequest;
import io.msmsm0320.deoldam.user.dto.request.UserProductUpdateRequest;
import io.msmsm0320.deoldam.user.dto.response.UserPointDepositResponse;
import io.msmsm0320.deoldam.user.dto.response.UserPointWithdrawalResponse;
import io.msmsm0320.deoldam.user.dto.response.UserProductCreateResponse;
import io.msmsm0320.deoldam.user.dto.response.UserProductThumbnailUpdateResponse;
import io.msmsm0320.deoldam.user.dto.response.UserProductUpdateResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserCommandController {

    // 포인트 충전 신청
    @PostMapping("/me/point/deposits")
    public UserPointDepositResponse depositPoint(@RequestBody UserPointDepositRequest request) {
        return new UserPointDepositResponse("CREATED");
    }

    // 포인트 출금 신청
    @PostMapping("/me/point/withdrawals")
    public UserPointWithdrawalResponse withdrawPoint(@RequestBody UserPointWithdrawalRequest request) {
        return new UserPointWithdrawalResponse("CREATED");
    }

    // 상품 생성 (multipart/form-data)
    @PostMapping(path = "/products", consumes = {"multipart/form-data"})
    public UserProductCreateResponse createProduct(@ModelAttribute UserProductCreateRequest request) {

        List<UserProductImageDto> images = List.of(
            new UserProductImageDto(8L, "/uploads/img1.jpg", 0),
            new UserProductImageDto(9L, "/uploads/img2.jpg", 1),
            new UserProductImageDto(10L, "/uploads/img3.jpg", 2)
        );

        return new UserProductCreateResponse(
            123L,
            request.getTitle(),
            request.getContent(),
            request.getStartPrice(),
            1L,
            images,
            "2025-11-11T12:00:00.000Z"
        );
    }

    // 상품 수정 (부분 수정, multipart/form-data)
    @PatchMapping(path = "/products/{productId}", consumes = {"multipart/form-data"})
    public UserProductUpdateResponse updateProduct(
        @PathVariable Long productId,
        @ModelAttribute UserProductUpdateRequest request
    ) {
        List<UserProductImageDto> images = List.of(
            new UserProductImageDto(10L, "/uploads/img3.jpg", 0),
            new UserProductImageDto(8L, "/uploads/img1.jpg", 1),
            new UserProductImageDto(9L, "/uploads/img2.jpg", 2)
        );

        return new UserProductUpdateResponse(
            productId,
            request.getTitle() != null ? request.getTitle() : "수정된 상품",
            request.getContent() != null ? request.getContent() : "수정된 설명",
            request.getStartPrice() != null ? request.getStartPrice() : 35000L,
            request.getThumbnailImageId() != null ? request.getThumbnailImageId() : 9L,
            images,
            "2025-11-11T12:30:00.000Z"
        );
    }

    // 썸네일 변경
    @PatchMapping("/products/{productId}/thumbnail")
    public UserProductThumbnailUpdateResponse updateThumbnail(
        @PathVariable Long productId,
        @RequestBody UserProductThumbnailUpdateRequest request
    ) {
        return new UserProductThumbnailUpdateResponse("Thumbnail updated");
    }
}

