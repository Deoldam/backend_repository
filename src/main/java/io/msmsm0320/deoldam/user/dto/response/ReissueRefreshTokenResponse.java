package io.msmsm0320.deoldam.user.dto.response;

public class ReissueRefreshTokenResponse {

    private String status;

    public ReissueRefreshTokenResponse() {
    }

    public ReissueRefreshTokenResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
