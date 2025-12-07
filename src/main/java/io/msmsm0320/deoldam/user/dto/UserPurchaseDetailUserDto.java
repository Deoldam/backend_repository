package io.msmsm0320.deoldam.user.dto;

public class UserPurchaseDetailUserDto {

    private Long id;
    private String nickname;
    private String profileImageUrl;
    private Double rating;
    private Integer totalSales;

    public UserPurchaseDetailUserDto() {
    }

    public UserPurchaseDetailUserDto(Long id,
        String nickname,
        String profileImageUrl,
        Double rating,
        Integer totalSales) {
        this.id = id;
        this.nickname = nickname;
        this.profileImageUrl = profileImageUrl;
        this.rating = rating;
        this.totalSales = totalSales;
    }

    public Long getId() { return id; }
    public String getNickname() { return nickname; }
    public String getProfileImageUrl() { return profileImageUrl; }
    public Double getRating() { return rating; }
    public Integer getTotalSales() { return totalSales; }
}
