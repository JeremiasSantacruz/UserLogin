package com.santacruz.user.infrastructure.controllers.port;

import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginResponseDto;

public interface LoginPort {

    LoginResponseDto login(String token);
}
