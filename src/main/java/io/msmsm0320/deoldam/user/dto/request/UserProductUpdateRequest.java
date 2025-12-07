package io.msmsm0320.deoldam.user.dto.request;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public class UserProductUpdateRequest {

    private String title;                    // 선택: 수정할 제목
    private String content;                  // 선택: 수정할 설명
    private Long startPrice;                 // 선택: 수정할 시작 가격

    private List<MultipartFile> newImages;   // 선택: 새로 추가될 이미지
    private List<Long> removeImageIds;       // 선택: 삭제할 이미지 ID 배열
    private List<Long> reorder;              // 선택: 이미지 순서 재배열 (이미지 ID 기준)

    private Long thumbnailImageId;           // 선택: 대표 이미지 변경

    public UserProductUpdateRequest() {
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

    public List<MultipartFile> getNewImages() {
        return newImages;
    }

    public List<Long> getRemoveImageIds() {
        return removeImageIds;
    }

    public List<Long> getReorder() {
        return reorder;
    }

    public Long getThumbnailImageId() {
        return thumbnailImageId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setStartPrice(Long startPrice) {
        this.startPrice = startPrice;
    }

    public void setNewImages(List<MultipartFile> newImages) {
        this.newImages = newImages;
    }

    public void setRemoveImageIds(List<Long> removeImageIds) {
        this.removeImageIds = removeImageIds;
    }

    public void setReorder(List<Long> reorder) {
        this.reorder = reorder;
    }

    public void setThumbnailImageId(Long thumbnailImageId) {
        this.thumbnailImageId = thumbnailImageId;
    }
}
