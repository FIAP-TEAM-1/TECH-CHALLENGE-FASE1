package com.fiap.tech_challenge_fase1.controller.handler;

import com.fiap.tech_challenge_fase1.dtos.ErrorResponseDto;
import com.fiap.tech_challenge_fase1.services.exception.DuplicateResourceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponseDto> handlerResourceNotFoundException(DuplicateResourceException ex) {
        var status = HttpStatus.CONFLICT;
        return ResponseEntity.status(status.value()).body(new ErrorResponseDto(
                status.value(),
                "Conflict",
                ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        Map<String, String> errosCampos = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errosCampos.put(error.getField(), error.getDefaultMessage());
        }

        var status = HttpStatus.BAD_REQUEST;

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("timestamp", LocalDateTime.now());
        resposta.put("status", status.value());
        resposta.put("erro", "Falha na validação dos dados");
        resposta.put("campos", errosCampos);

        return ResponseEntity.status(status).body(resposta);
    }


}
