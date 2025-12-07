package io.msmsm0320.deoldam.user.dto;

public class UserPublicListingUserDto {

    private Long id;
    private String nickname;

    public UserPublicListingUserDto() {
    }

    public UserPublicListingUserDto(Long id, String nickname) {
        this.id = id;
        this.nickname = nickname;
    }

    public Long getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }
}

