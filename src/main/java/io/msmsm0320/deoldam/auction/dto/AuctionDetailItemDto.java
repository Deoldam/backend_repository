package io.msmsm0320.deoldam.auction.dto;

import java.util.List;

public class AuctionDetailItemDto {

    private Long itemId;
    private String title;
    private String description;
    private List<String> images;     // ["https://.../1.jpg", ...]
    private Integer thumbnailIndex;  // thumnailIndex → thumbnailIndex 로 정리
    private Long categoryId;

    public AuctionDetailItemDto() {
    }

    public AuctionDetailItemDto(Long itemId,
        String title,
        String description,
        List<String> images,
        Integer thumbnailIndex,
        Long categoryId) {
        this.itemId = itemId;
        this.title = title;
        this.description = description;
        this.images = images;
        this.thumbnailIndex = thumbnailIndex;
        this.categoryId = categoryId;
    }

    public Long getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public List<String> getImages() { return images; }
    public Integer getThumbnailIndex() { return thumbnailIndex; }
    public Long getCategoryId() { return categoryId; }
}
