package io.msmsm0320.deoldam.user.dto;

public class UserPurchaseShippingDto {

    private String state;
    private String trackingNo;
    private String carrier;
    private String updatedAt;

    public UserPurchaseShippingDto() {
    }

    public UserPurchaseShippingDto(String state,
        String trackingNo,
        String carrier,
        String updatedAt) {
        this.state = state;
        this.trackingNo = trackingNo;
        this.carrier = carrier;
        this.updatedAt = updatedAt;
    }

    public String getState() { return state; }
    public String getTrackingNo() { return trackingNo; }
    public String getCarrier() { return carrier; }
    public String getUpdatedAt() { return updatedAt; }
}


