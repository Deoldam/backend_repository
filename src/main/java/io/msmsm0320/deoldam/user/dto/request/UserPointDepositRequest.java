package io.msmsm0320.deoldam.user.dto.request;

public class UserPointDepositRequest {

    private Long amount;            // 필수, 1 이상
    private String accountNumber;   // 필수
    private String bankCode;        // 선택
    private String depositorName;   // 선택
    private String memo;            // 선택

    public UserPointDepositRequest() {
    }

    public Long getAmount() {
        return amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBankCode() {
        return bankCode;
    }

    public String getDepositorName() {
        return depositorName;
    }

    public String getMemo() {
        return memo;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public void setDepositorName(String depositorName) {
        this.depositorName = depositorName;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }
}
