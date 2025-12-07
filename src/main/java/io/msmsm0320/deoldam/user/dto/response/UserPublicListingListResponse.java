package io.msmsm0320.deoldam.user.dto.response;

import io.msmsm0320.deoldam.user.dto.UserPublicListingItemDto;
import io.msmsm0320.deoldam.user.dto.UserPublicListingSummaryDto;
import io.msmsm0320.deoldam.user.dto.UserPublicListingUserDto;
import java.util.List;

public class UserPublicListingListResponse {

    private UserPublicListingUserDto user;
    private List<UserPublicListingItemDto> items;
    private UserPublicListingSummaryDto summary;
    private String nextCursor;

    public UserPublicListingListResponse() {
    }

    public UserPublicListingListResponse(UserPublicListingUserDto user,
        List<UserPublicListingItemDto> items,
        UserPublicListingSummaryDto summary,
        String nextCursor) {
        this.user = user;
        this.items = items;
        this.summary = summary;
        this.nextCursor = nextCursor;
    }

    public UserPublicListingUserDto getUser() {
        return user;
    }

    public List<UserPublicListingItemDto> getItems() {
        return items;
    }

    public UserPublicListingSummaryDto getSummary() {
        return summary;
    }

    public String getNextCursor() {
        return nextCursor;
    }
}

