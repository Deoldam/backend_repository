package io.msmsm0320.deoldam.user.app.query;

import io.msmsm0320.deoldam.user.dto.response.UserMeResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserQueryService {
    UserMeResponse getMe(@AuthenticationPrincipal UserDetails userDetails);
}
