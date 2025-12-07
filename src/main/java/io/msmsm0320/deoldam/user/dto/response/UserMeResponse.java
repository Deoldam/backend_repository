package io.msmsm0320.deoldam.user.dto.response;

public class UserMeResponse {

    private Long id;
    private String email;
    private String name;
    private String nickname;
    private String phone;
    private String role;
    private Integer trustScore;
    private Integer point;
    private String status;
    private String createdAt;
    private String updatedAt;

    public UserMeResponse() {
    }

    public UserMeResponse(Long id,
        String email,
        String name,
        String nickname,
        String phone,
        String role,
        Integer trustScore,
        Integer point,
        String status,
        String createdAt,
        String updatedAt) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.nickname = nickname;
        this.phone = phone;
        this.role = role;
        this.trustScore = trustScore;
        this.point = point;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }

    public Integer getTrustScore() {
        return trustScore;
    }

    public Integer getPoint() {
        return point;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }
}

