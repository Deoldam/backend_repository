package io.msmsm0320.deoldam.user.dto.request;

public class ReissueAccessTokenRequest {

    private String refreshToken;

    public ReissueAccessTokenRequest() {
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}

