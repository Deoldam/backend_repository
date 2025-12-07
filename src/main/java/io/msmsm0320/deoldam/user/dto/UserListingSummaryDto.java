package io.msmsm0320.deoldam.user.dto;

public class UserListingSummaryDto {

    private Long totalActive;
    private Long totalCompleted;
    private Long totalFailed;
    private Long totalCancelled;

    public UserListingSummaryDto() {
    }

    public UserListingSummaryDto(Long totalActive,
        Long totalCompleted,
        Long totalFailed,
        Long totalCancelled) {
        this.totalActive = totalActive;
        this.totalCompleted = totalCompleted;
        this.totalFailed = totalFailed;
        this.totalCancelled = totalCancelled;
    }

    public Long getTotalActive() { return totalActive; }
    public Long getTotalCompleted() { return totalCompleted; }
    public Long getTotalFailed() { return totalFailed; }
    public Long getTotalCancelled() { return totalCancelled; }
}

