package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserListingItemDto;
import io.msmsm0320.deoldam.user.dto.UserListingSummaryDto;
import java.util.List;

public class UserListingListResponse {

    private List<UserListingItemDto> items;
    private UserListingSummaryDto summary;
    private String nextCursor;

    public UserListingListResponse() {
    }

    public UserListingListResponse(List<UserListingItemDto> items,
        UserListingSummaryDto summary,
        String nextCursor) {
        this.items = items;
        this.summary = summary;
        this.nextCursor = nextCursor;
    }

    public List<UserListingItemDto> getItems() {
        return items;
    }

    public UserListingSummaryDto getSummary() {
        return summary;
    }

    public String getNextCursor() {
        return nextCursor;
    }
}

