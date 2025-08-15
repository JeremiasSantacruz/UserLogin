package com.santacruz.user.application;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

public class JWTUseCaseTest {

    @Test
    public void generateToken_shouldReturnToken() {
        JWTUseCase jwtUseCase = new JWTUseCase();
        ReflectionTestUtils.setField(jwtUseCase, "secret", "U2FudGFjcnV6IS5TYW50YWNydXohLlNhbnRhY3J1eiEuU2FudGFjcnV6IS5TYW50YWNydXohLlNhbnRhY3J1eiEuU2FudGFjcnV6IS5TYW50YWNydXohLlNhbnRhY3J1eiEuU2FudGFjcnV6IS4=");
        ReflectionTestUtils.setField(jwtUseCase, "expiration", 3600000L); // 1 hora
        String token = jwtUseCase.generateToken();
        assertNotNull(token);
        assertTrue(token.length() > 10);
    }
}
