package com.santacruz.user.infrastructure.controllers.inbound;

import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginRequest;
import com.santacruz.user.infrastructure.controllers.inbound.dto.LoginResponseDto;
import com.santacruz.user.infrastructure.controllers.port.LoginPort;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class LoginController {
    private final LoginPort loginPort;

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequest loginRequest){
        return loginPort.login(loginRequest.getToken());
    }
}
