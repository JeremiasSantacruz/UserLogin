package com.santacruz.user.infrastructure.controllers.inbound;

import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpResponseDto;
import com.santacruz.user.infrastructure.controllers.port.SignUpPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final SignUpPort signUpPort;

    @PostMapping("/sign-up")
    @ResponseStatus(HttpStatus.CREATED)
    public SignUpResponseDto signUp(@RequestBody @Validated SignUpDto signUpDto){
        return signUpPort.signUp(signUpDto);
    }
}
