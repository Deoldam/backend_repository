package io.msmsm0320.deoldam.user.dto;

public class UserPurchaseImageDto {

    private Long id;
    private String url;
    private Integer index;

    public UserPurchaseImageDto() {}

    public UserPurchaseImageDto(Long id, String url, Integer index) {
        this.id = id;
        this.url = url;
        this.index = index;
    }

    public Long getId() { return id; }
    public String getUrl() { return url; }
    public Integer getIndex() { return index; }
}

