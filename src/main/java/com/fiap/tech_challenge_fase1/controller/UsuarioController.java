package com.fiap.tech_challenge_fase1.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fiap.tech_challenge_fase1.dtos.UsuarioRequestDto;
import com.fiap.tech_challenge_fase1.dtos.UsuarioResponseDto;
import com.fiap.tech_challenge_fase1.services.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @Validated
    public ResponseEntity<String> createUser(@Valid @RequestBody UsuarioRequestDto usuarioRequestDto) {
        usuarioService.saveUsuario(usuarioRequestDto);
        return ResponseEntity.ok("Usuário criado com sucesso");
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioResponseDto> getUserByEmail(@PathVariable String email) {
        var usuarioResponseDto = usuarioService.findByEmail(email);
        return ResponseEntity.ok(usuarioResponseDto);
    }
}
