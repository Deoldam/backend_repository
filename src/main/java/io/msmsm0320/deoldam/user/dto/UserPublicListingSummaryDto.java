package io.msmsm0320.deoldam.user.dto;

public class UserPublicListingSummaryDto {

    private Long totalActive;
    private Long totalCompleted;
    private Double successRate;   // 92.0 처럼 소수점

    public UserPublicListingSummaryDto() {
    }

    public UserPublicListingSummaryDto(Long totalActive,
        Long totalCompleted,
        Double successRate) {
        this.totalActive = totalActive;
        this.totalCompleted = totalCompleted;
        this.successRate = successRate;
    }

    public Long getTotalActive() {
        return totalActive;
    }

    public Long getTotalCompleted() {
        return totalCompleted;
    }

    public Double getSuccessRate() {
        return successRate;
    }
}

