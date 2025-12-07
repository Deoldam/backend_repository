package io.msmsm0320.deoldam.user.dto;

public class UserPurchaseUserDto {

    private Long id;
    private String nickname;

    public UserPurchaseUserDto() {}

    public UserPurchaseUserDto(Long id, String nickname) {
        this.id = id;
        this.nickname = nickname;
    }

    public Long getId() { return id; }
    public String getNickname() { return nickname; }
}

