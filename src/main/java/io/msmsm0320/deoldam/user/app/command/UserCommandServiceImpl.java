package io.msmsm0320.deoldam.user.app.command;

import io.msmsm0320.deoldam.common.exception.BusinessException;
import io.msmsm0320.deoldam.common.exception.ErrorCode;
import io.msmsm0320.deoldam.user.dao.UserRepository;
import io.msmsm0320.deoldam.user.dto.request.LoginRequest;
import io.msmsm0320.deoldam.user.dto.request.SignupRequest;
import io.msmsm0320.deoldam.user.dto.response.LoginResponse;
import io.msmsm0320.deoldam.user.entity.User;
import io.msmsm0320.deoldam.user.entity.role.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void signup(SignupRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new BusinessException(ErrorCode.DUPLICATE_EMAIL);
        }

        if(userRepository.existsByNickname(request.getNickname())){
            throw new BusinessException(ErrorCode.DUPLICATE_NICKNAME);
        }
        // 3) ROLE 파싱 및 검증
        UserRole role = parseRole(request.getRole());

        // 4) 비밀번호 인코딩
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // 5) User 엔티티 생성
        User user = User.builder()
            .email(request.getEmail())
            .password(encodedPassword)
            .name(request.getName())
            .nickname(request.getNickname())
            .phone(request.getPhone())
            .role(role)
            .build();

        // 6) 저장
        userRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        return null;
    }

    private UserRole parseRole(String roleStr) {
        // null 또는 빈 값이면 기본 USER로
        if (roleStr == null || roleStr.isBlank()) {
            return UserRole.USER;
        }

        UserRole role;
        try {
            role = UserRole.valueOf(roleStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            // enum에 없는 값이면 INVALID_ROLE
            throw new BusinessException(ErrorCode.INVALID_ROLE);
        }

        // 회원가입 단계에서 ADMIN 같은 건 금지한다고 가정
        if (role == UserRole.ADMIN) {
            throw new BusinessException(ErrorCode.INVALID_ROLE);
        }

        return role;
    }


}


