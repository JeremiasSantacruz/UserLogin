package com.santacruz.user.application;

import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SignUpValidationServiceTest {

    private final SignUpValidationService validationService = new SignUpValidationService();

    @Test
    void validate_validData() {
        SignUpDto dto = SignUpDto.builder()
                .email("test@mail.com")
                .password("Abcdef12")
                .build();
        assertDoesNotThrow(() -> validationService.validate(dto));
    }

    @Test
    void validate_invalidEmail() {
        SignUpDto dto = SignUpDto.builder()
                .email("bademail")
                .password("Abcdef12")
                .build();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> validationService.validate(dto));
        assertTrue(ex.getMessage().toLowerCase().contains("email"));
    }

    @Test
    void validate_invalidPassword() {
        SignUpDto dto = SignUpDto.builder()
                .email("test@mail.com")
                .password("abc")
                .build();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> validationService.validate(dto));
        assertTrue(ex.getMessage().toLowerCase().contains("contraseña"));
    }
}
