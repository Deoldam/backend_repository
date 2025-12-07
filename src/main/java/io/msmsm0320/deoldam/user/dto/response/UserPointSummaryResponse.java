package io.msmsm0320.deoldam.user.dto.response;

public class UserPointSummaryResponse {

    private Long currentPoint;        // 현재 보유 포인트
    private Long availablePoint;      // 사용 가능 포인트
    private Long pendingWithdrawal;   // 출금 대기 금액
    private String lastUpdatedAt;     // ISO-8601 날짜 문자열

    public UserPointSummaryResponse() {
    }

    public UserPointSummaryResponse(Long currentPoint,
        Long availablePoint,
        Long pendingWithdrawal,
        String lastUpdatedAt) {
        this.currentPoint = currentPoint;
        this.availablePoint = availablePoint;
        this.pendingWithdrawal = pendingWithdrawal;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public Long getCurrentPoint() {
        return currentPoint;
    }

    public Long getAvailablePoint() {
        return availablePoint;
    }

    public Long getPendingWithdrawal() {
        return pendingWithdrawal;
    }

    public String getLastUpdatedAt() {
        return lastUpdatedAt;
    }
}


