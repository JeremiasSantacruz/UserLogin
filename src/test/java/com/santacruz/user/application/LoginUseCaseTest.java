package com.santacruz.user.application;

import com.santacruz.user.application.mapper.LoginMapper;
import com.santacruz.user.application.port.UserRepositoryPort;
import com.santacruz.user.config.encrypt.AESEncryptor;
import com.santacruz.user.domain.model.User;
import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoginUseCaseTest {

    @Mock
    private AESEncryptor passwordsEncryptor;
    @Mock
    private JWTUseCase jwtUseCase;
    @Mock
    private UserRepositoryPort userRepositoryPort;
    @Mock
    private LoginMapper loginMapper;

    @InjectMocks
    private LoginUseCase loginUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void login_success() {
        String token = "token123";
        User user = User.builder()
                .email("test@mail.com")
                .password("encrypted")
                .token(token)
                .lastLogin(LocalDateTime.now())
                .build();
        when(userRepositoryPort.findByToken(token)).thenReturn(Optional.of(user));
        when(jwtUseCase.generateToken()).thenReturn("newToken");
        when(userRepositoryPort.save(any(User.class))).thenReturn(user);
        when(passwordsEncryptor.decrypt(anyString())).thenReturn("123456");

        LoginResponseDto response = loginUseCase.login(token);
        assertNotNull(response);
        verify(userRepositoryPort).findByToken(token);
        verify(userRepositoryPort).save(any(User.class));
    }

    @Test
    void login_userNotFound() {
        String token = "notfound";
        when(userRepositoryPort.findByToken(token)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> loginUseCase.login(token));
    }
}
