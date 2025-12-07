package io.msmsm0320.deoldam.user.dto.response;

public class UserPointWithdrawalResponse {

    private String status;

    public UserPointWithdrawalResponse() {
    }

    public UserPointWithdrawalResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
