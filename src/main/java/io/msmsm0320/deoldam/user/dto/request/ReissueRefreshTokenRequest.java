package io.msmsm0320.deoldam.user.dto.request;

public class ReissueRefreshTokenRequest {

    private String refreshToken;

    public ReissueRefreshTokenRequest() {
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}

