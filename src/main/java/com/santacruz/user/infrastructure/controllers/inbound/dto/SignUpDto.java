package com.santacruz.user.infrastructure.controllers.inbound.dto;


import lombok.Builder;
import lombok.Data;
import org.springframework.lang.Nullable;

import javax.validation.constraints.*;
import java.util.List;

@Data
@Builder
public class SignUpDto {
    @Email(message = "El formato del email no es válido", regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @Nullable
    private String name;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 12, message = "La contraseña debe tener entre 8 y 12 caracteres")
    @Pattern(regexp = "^(?=.*[A-Z])[a-zA-Z]*(\\d{0,2})[a-zA-Z]*$", message = "La contraseña debe contener una mayúscula y máximo 2 números")
    private String password;

    @Nullable
    private List<PhonesDto> phones;

}
