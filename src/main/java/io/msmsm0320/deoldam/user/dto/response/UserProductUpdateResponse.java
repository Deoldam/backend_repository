package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserProductImageDto;
import java.util.List;

public class UserProductUpdateResponse {

    private Long id;
    private String title;
    private String content;
    private Long startPrice;
    private Long thumbnailImageId;
    private List<UserProductImageDto> images;
    private String updatedAt;   // "2025-11-11T12:30:00.000Z"

    public UserProductUpdateResponse() {
    }

    public UserProductUpdateResponse(Long id,
        String title,
        String content,
        Long startPrice,
        Long thumbnailImageId,
        List<UserProductImageDto> images,
        String updatedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.startPrice = startPrice;
        this.thumbnailImageId = thumbnailImageId;
        this.images = images;
        this.updatedAt = updatedAt;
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

    public String getUpdatedAt() {
        return updatedAt;
    }
}
