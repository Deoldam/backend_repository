package io.msmsm0320.deoldam.user.dto.request;

public class UserProductThumbnailUpdateRequest {

    private Long thumbnailImageId;   // 필수

    public UserProductThumbnailUpdateRequest() {
    }

    public UserProductThumbnailUpdateRequest(Long thumbnailImageId) {
        this.thumbnailImageId = thumbnailImageId;
    }

    public Long getThumbnailImageId() {
        return thumbnailImageId;
    }

    public void setThumbnailImageId(Long thumbnailImageId) {
        this.thumbnailImageId = thumbnailImageId;
    }
}
