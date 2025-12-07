package io.msmsm0320.deoldam.user.app.command;

import io.msmsm0320.deoldam.user.dto.request.LoginRequest;
import io.msmsm0320.deoldam.user.dto.request.SignupRequest;
import io.msmsm0320.deoldam.user.dto.response.LoginResponse;

public interface UserCommandService {
    void signup(SignupRequest signupRequest);
    LoginResponse login(LoginRequest loginRequest);

}
