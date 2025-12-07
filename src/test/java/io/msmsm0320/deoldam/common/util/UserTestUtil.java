package io.msmsm0320.deoldam.common.util;

import io.msmsm0320.deoldam.user.dto.request.SignupRequest;
import io.msmsm0320.deoldam.user.entity.User;
import io.msmsm0320.deoldam.user.entity.role.UserRole;

public class UserTestUtil {
    /***** SignupRequest 관련 *****/
    public static SignupRequest createSignupRequest(
        String email,
        String password,
        String name,
        String nickname,
        String phone,
        String role
    ) {
        SignupRequest request = new SignupRequest();
        request.setEmail(email);
        request.setPassword(password);
        request.setName(name);
        request.setNickname(nickname);
        request.setPhone(phone);
        request.setRole(role);
        return request;
    }

    public static SignupRequest createDefaultSignupRequest() {
        return createSignupRequest(
            "test@test.com",
            "password1234",
            "홍길동",
            "길동이",
            "010-1111-2222",
            "USER"
        );
    }

    /***** User 관련 *****/
    public static User createUser(Long id, SignupRequest request, String encodedPassword, UserRole role) {
        return User.builder()
            .id(id) // 빌더에 id 없으면 제거
            .email(request.getEmail())
            .password(encodedPassword)
            .name(request.getName())
            .nickname(request.getNickname())
            .phone(request.getPhone())
            .role(role)
            .build();
    }

    public static User createUser(
        Long id,
        String email,
        String encodedPassword,
        String name,
        String nickname,
        String phone,
        UserRole role
    ) {
        return User.builder()
            .id(id)
            .email(email)
            .password(encodedPassword)
            .name(name)
            .nickname(nickname)
            .phone(phone)
            .role(role)
            .build();
    }

}
