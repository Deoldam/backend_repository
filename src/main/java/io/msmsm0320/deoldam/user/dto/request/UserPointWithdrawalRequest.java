package io.msmsm0320.deoldam.user.dto.request;

public class UserPointWithdrawalRequest {

    // 출금 금액(1 이상, available_point 이하여야 함)
    private Long amount;

    // 출금 계좌번호(예: 12345678-12-34567)
    private String accountNumber;

    // 은행 코드(예: KB, SH, KAKAO)
    private String bankCode;

    // 예금주명
    private String holderName;

    // 선택 메모
    private String memo;

    public UserPointWithdrawalRequest() {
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

    public String getHolderName() {
        return holderName;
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

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }
}
