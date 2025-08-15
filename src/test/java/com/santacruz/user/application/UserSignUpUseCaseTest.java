package com.santacruz.user.application;

import com.santacruz.user.application.mapper.UserMapper;
import com.santacruz.user.application.port.UserRepositoryPort;
import com.santacruz.user.config.encrypt.AESEncryptor;
import com.santacruz.user.domain.model.User;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserSignUpUseCaseTest {

    @Mock
    private AESEncryptor passwordEncoder;
    @Mock
    private UserRepositoryPort userRepositoryPort;
    @Mock
    private JWTUseCase jwtService;
    @Mock
    private SignUpValidationService signUpValidationService;

    @InjectMocks
    private UserSignUpUseCase userSignUpUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void signUp_success() {
        SignUpDto dto = SignUpDto.builder()
                .email("nuevo@mail.com")
                .password("Abcdef12")
                .name("Nuevo")
                .build();
        when(userRepositoryPort.findByEmail("nuevo@mail.com")).thenReturn(Optional.empty());
        when(jwtService.generateToken()).thenReturn("token123");
        when(passwordEncoder.encrypt("Abcdef12")).thenReturn("encrypted");
        User user = User.builder()
                .id(UUID.randomUUID())
                .email("nuevo@mail.com")
                .password("encrypted")
                .token("token123")
                .created(LocalDateTime.now())
                .lastLogin(LocalDateTime.now())
                .isActive(true)
                .build();
        when(userRepositoryPort.save(any(User.class))).thenReturn(user);

        SignUpResponseDto response = userSignUpUseCase.signUp(dto);
        assertNotNull(response);
        assertEquals("nuevo@mail.com", response.getId() != null ? user.getEmail() : null); // Verifica que el usuario fue creado
        verify(userRepositoryPort).save(any(User.class));
    }

    @Test
    void signUp_userAlreadyExists() {
        SignUpDto dto = SignUpDto.builder()
                .email("existe@mail.com")
                .password("Abcdef12")
                .build();
        User existingUser = User.builder().email("existe@mail.com").build();
        when(userRepositoryPort.findByEmail("existe@mail.com")).thenReturn(Optional.of(existingUser));
        assertThrows(IllegalArgumentException.class, () -> userSignUpUseCase.signUp(dto));
    }
}
