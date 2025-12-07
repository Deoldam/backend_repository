package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserPurchaseItemDto;
import java.util.List;

public class UserPurchaseListResponse {

    private List<UserPurchaseItemDto> items;
    private String nextCursor;

    public UserPurchaseListResponse() {
    }

    public UserPurchaseListResponse(List<UserPurchaseItemDto> items, String nextCursor) {
        this.items = items;
        this.nextCursor = nextCursor;
    }

    public List<UserPurchaseItemDto> getItems() {
        return items;
    }

    public String getNextCursor() {
        return nextCursor;
    }
}

