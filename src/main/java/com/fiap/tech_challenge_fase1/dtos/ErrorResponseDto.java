package com.fiap.tech_challenge_fase1.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        int status,
        String error,
        String message
) {}