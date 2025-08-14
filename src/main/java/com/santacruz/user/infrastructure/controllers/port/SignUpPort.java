package com.santacruz.user.infrastructure.controllers.port;

import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpResponseDto;

public interface SignUpPort {

    SignUpResponseDto signUp(SignUpDto signUp);
}
