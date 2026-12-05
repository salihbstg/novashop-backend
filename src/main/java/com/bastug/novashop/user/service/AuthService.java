package com.bastug.novashop.user.service;

import com.bastug.novashop.user.dto.authdto.*;
import com.bastug.novashop.user.dto.userdto.UserResponse;

public interface AuthService {
    UserResponse register(RegisterRequest registerRequest);

    AuthResponse login(LoginRequest loginRequest);

    AuthResponse refreshToken(RefreshTokenRequest refreshToken);

    String changePassword(ChangePasswordRequest changePasswordRequest);
}
