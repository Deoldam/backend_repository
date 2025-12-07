package io.msmsm0320.deoldam.user.dto.response;

public class ReissueAccessTokenResponse {

    private String status;

    public ReissueAccessTokenResponse() {
    }

    public ReissueAccessTokenResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
