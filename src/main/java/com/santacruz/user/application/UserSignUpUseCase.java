package com.santacruz.user.application;

import com.santacruz.user.application.mapper.UserMapper;
import com.santacruz.user.application.port.UserRepositoryPort;
import com.santacruz.user.config.encrypt.AESEncryptor;
import com.santacruz.user.domain.model.User;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpResponseDto;
import com.santacruz.user.infrastructure.controllers.port.SignUpPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserSignUpUseCase implements SignUpPort {

    private final AESEncryptor passwordEncoder;
    private final UserRepositoryPort userRepositoryPort;
    private final JWTUseCase jwtService;
    private final SignUpValidationService signUpValidationService;

    @Override
    public SignUpResponseDto signUp(SignUpDto signUp) {
        signUpValidationService.validate(signUp);
        checkUser(signUp);
        User user = mapToEntity(signUp);

        User saved = userRepositoryPort.save(user);

        return SignUpResponseDto.builder()
                .id(saved.getId())
                .created(saved.getCreated())
                .lastLogin(saved.getLastLogin())
                .token(user.getToken())
                .isActive(saved.getIsActive())
                .build();
    }

    private User mapToEntity(SignUpDto signUp) {
        String token = jwtService.generateToken();
        String encodedPassword = passwordEncoder.encrypt(signUp.getPassword());
        User user = UserMapper.toUser(signUp, encodedPassword, token);
        return user;
    }

    private void checkUser(SignUpDto signUp) {
        Optional<User> existing = userRepositoryPort.findByEmail(signUp.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("El usuario ya existe");
        }
    }
}
