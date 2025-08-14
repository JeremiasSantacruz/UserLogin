package com.santacruz.user.application.mapper;

import com.santacruz.user.domain.model.User;
import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginResponseDto;

import java.util.stream.Collectors;

public class LoginMapper {

    public static LoginResponseDto toLoginResponse(User user, String password) {
        return LoginResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .created(user.getCreated())
                .lastLogin(user.getLastLogin())
                .token(user.getToken())
                .isActive(user.getIsActive())
                .password(password)
                .email(user.getEmail())
                .phones(
                        user.getPhones().stream().map(PhonesMapper::toDto).collect(Collectors.toList())
                )
                .build();
    }

}
