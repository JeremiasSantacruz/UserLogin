package com.santacruz.user.application;

import com.santacruz.user.infrastructure.controllers.inbound.dto.SignUpDto;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class SignUpValidationService {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Z])(?=(?:[^\\d]*\\d){2}[^\\d]*$)[A-Za-z\\d]{8,12}$");

    public void validate(SignUpDto signUp) {
        if (signUp.getEmail() == null || !EMAIL_PATTERN.matcher(signUp.getEmail()).matches()) {
            throw new IllegalArgumentException("El formato del email no es válido");
        }
        if (signUp.getPassword() == null || !PASSWORD_PATTERN.matcher(signUp.getPassword()).matches()) {
            throw new IllegalArgumentException("La contraseña no cumple con el formato requerido");
        }
    }
}

