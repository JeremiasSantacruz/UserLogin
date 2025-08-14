package com.santacruz.user.application;

import com.santacruz.user.application.mapper.LoginMapper;
import com.santacruz.user.application.port.UserRepositoryPort;
import com.santacruz.user.config.encrypt.AESEncryptor;
import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginResponseDto;
import com.santacruz.user.infrastructure.controllers.port.LoginPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoginUseCase implements LoginPort {

    private final AESEncryptor passwordsEncryptor;
    private final JWTUseCase jwtUseCase;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public LoginResponseDto login(String token){
        var user = userRepositoryPort.findByToken(token);
        if (user.isEmpty()) {
            throw new IllegalArgumentException("El usuario no existe");
        }
        var entity = user.get();
        entity.setLastLogin(LocalDateTime.now());
        entity.setToken(jwtUseCase.generateToken());
        var result = userRepositoryPort.save(entity);

        return LoginMapper.toLoginResponse(result, passwordsEncryptor.decrypt(result.getPassword()));
    }
}
