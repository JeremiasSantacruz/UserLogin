package com.santacruz.user.infrastructure.error;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorItem {
    private Instant timestamp;
    private int codigo;
    private String detail;
}
