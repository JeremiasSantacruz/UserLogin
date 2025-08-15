package com.santacruz.user.application.mapper;

import com.santacruz.user.domain.model.Phones;
import com.santacruz.user.domain.model.User;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public static User toUser(SignUpDto signUpDto, String encodedPassword, String token) {
        List<Phones> phones;
        if (signUpDto.getPhones() == null || signUpDto.getPhones().isEmpty()) {
            phones = null;
        } else {
            phones = signUpDto.getPhones().stream().map(PhonesMapper::toPhone).collect(Collectors.toList());
        }
        return User.builder()
                .lastLogin(LocalDateTime.now())
                .email(signUpDto.getEmail())
                .name(signUpDto.getName())
                .password(encodedPassword)
                .token(token)
                .isActive(true)
                .phones(phones)
                .build();
    }

}
