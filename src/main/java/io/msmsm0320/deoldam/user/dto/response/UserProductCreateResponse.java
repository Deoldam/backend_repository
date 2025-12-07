package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserProductImageDto;
import java.util.List;

public class UserProductCreateResponse {

    private Long id;
    private String title;
    private String content;
    private Long startPrice;
    private Long thumbnailImageId;
    private List<UserProductImageDto> images;
    private String createdAt;   // "2025-11-11T12:00:00.000Z"

    public UserProductCreateResponse() {
    }

    public UserProductCreateResponse(Long id,
        String title,
        String content,
        Long startPrice,
        Long thumbnailImageId,
        List<UserProductImageDto> images,
        String createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.startPrice = startPrice;
        this.thumbnailImageId = thumbnailImageId;
        this.images = images;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Long getStartPrice() {
        return startPrice;
    }

    public Long getThumbnailImageId() {
        return thumbnailImageId;
    }

    public List<UserProductImageDto> getImages() {
        return images;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
