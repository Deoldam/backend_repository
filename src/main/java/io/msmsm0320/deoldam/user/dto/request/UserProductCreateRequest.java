package io.msmsm0320.deoldam.user.dto.request;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public class UserProductCreateRequest {

    private String title;                 // 상품 제목 (필수)
    private String content;               // 상품 설명 (필수)
    private Long startPrice;              // 시작 가격 (필수)
    private Integer thumbnailIndex;       // 대표 이미지로 사용할 업로드 순번 (필수)
    private List<MultipartFile> images;   // 상품 이미지들 (필수)

    public UserProductCreateRequest() {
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

    public Integer getThumbnailIndex() {
        return thumbnailIndex;
    }

    public List<MultipartFile> getImages() {
        return images;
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

    public void setThumbnailIndex(Integer thumbnailIndex) {
        this.thumbnailIndex = thumbnailIndex;
    }

    public void setImages(List<MultipartFile> images) {
        this.images = images;
    }
}

