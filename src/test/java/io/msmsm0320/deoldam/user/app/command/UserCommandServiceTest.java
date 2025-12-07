package io.msmsm0320.deoldam.user.app.command;

import io.msmsm0320.deoldam.common.util.UserTestUtil;
import io.msmsm0320.deoldam.user.dao.UserRepository;
import io.msmsm0320.deoldam.user.dto.request.SignupRequest;
import io.msmsm0320.deoldam.user.entity.User;
import io.msmsm0320.deoldam.user.entity.role.UserRole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static io.msmsm0320.deoldam.common.util.UserTestUtil.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class UserCommandServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserCommandServiceImpl userCommandService;

    @Nested
    @DisplayName("회원가입(Signup)")
    class Signup {

        @Test
        @DisplayName("성공 - 이메일/닉네임 중복이 아니면 User 생성")
        void success() {
            // given
            SignupRequest request = createSignupRequest(
                "test@test.com",
                "password1234",
                "홍길동",
                "길동이",
                "010-1111-2222",
                "USER"
            );

            given(userRepository.existsByEmail(request.getEmail())).willReturn(false);
            given(userRepository.existsByNickname(request.getNickname())).willReturn(false);
            given(passwordEncoder.encode(request.getPassword())).willReturn("encodedPw");

            User savedUser = createUser(1L, request, "encodedPw", UserRole.USER);
            given(userRepository.save(any(User.class))).willReturn(savedUser);

            // when & then
            assertThatCode(() -> userCommandService.signup(request))
                .doesNotThrowAnyException();

            then(userRepository).should().existsByEmail(request.getEmail());
            then(userRepository).should().existsByNickname(request.getNickname());
            then(userRepository).should().save(any(User.class));
        }
    }
}
