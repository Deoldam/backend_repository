package io.msmsm0320.deoldam.user.dto.response;

public class OauthLoginResponse {

    private String status;

    public OauthLoginResponse() {
    }

    public OauthLoginResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
