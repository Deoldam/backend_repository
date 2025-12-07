package io.msmsm0320.deoldam.user.api.command;

import io.msmsm0320.deoldam.user.dto.request.ConfirmEmailRequest;
import io.msmsm0320.deoldam.user.dto.request.LoginRequest;
import io.msmsm0320.deoldam.user.dto.request.ReissueAccessTokenRequest;
import io.msmsm0320.deoldam.user.dto.request.ReissueRefreshTokenRequest;
import io.msmsm0320.deoldam.user.dto.request.SignupRequest;
import io.msmsm0320.deoldam.user.dto.response.LoginResponse;
import io.msmsm0320.deoldam.user.dto.response.OauthLoginResponse;
import io.msmsm0320.deoldam.user.dto.response.ReissueAccessTokenResponse;
import io.msmsm0320.deoldam.user.dto.response.ReissueRefreshTokenResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthCommandController {

    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> signup(@RequestBody SignupRequest request) {
        // TODO: 실제 구현 전까지는 그냥 항상 CREATED 반환
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(Map.of("status", "CREATED"));
    }

    @PostMapping("/confirm-email")
    public ResponseEntity<Map<String, String>> confirmEmail(@RequestBody ConfirmEmailRequest request) {
        // TODO: 이메일 인증 로직 대신 Mock
        return ResponseEntity.status(HttpStatus.ACCEPTED)
            .body(Map.of("status", "ACCEPTED"));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // 간단한 Mock: 아이디/비번 상관없이 토큰 반환
        String mockToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.mock.mock.mock";
        return ResponseEntity.ok(
            new LoginResponse(mockToken, "Bearer")
        );
    }

    @PostMapping("/reissue/access")
    public ResponseEntity<ReissueAccessTokenResponse> reissueAccess(@RequestBody ReissueAccessTokenRequest request) {
        // TODO: refreshToken 검증 대신 항상 OK
        return ResponseEntity.ok(new ReissueAccessTokenResponse("OK"));
    }

    @PostMapping("/reissue/refresh")
    public ResponseEntity<ReissueRefreshTokenResponse> reissueRefresh(@RequestBody ReissueRefreshTokenRequest request) {
        // TODO: 로그아웃 토큰/횟수 제한 등은 나중에
        return ResponseEntity.ok(new ReissueRefreshTokenResponse("OK"));
    }

    @PostMapping("/oauth/{provider}")
    public ResponseEntity<OauthLoginResponse> oauthLogin(@PathVariable String provider) {
        // TODO: provider(kakao/naver/google)에 따라 분기하는 건 나중에
        return ResponseEntity.ok(new OauthLoginResponse("OK"));
    }
}

