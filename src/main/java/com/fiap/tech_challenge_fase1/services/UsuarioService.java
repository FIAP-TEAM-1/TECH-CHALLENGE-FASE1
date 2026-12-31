package com.fiap.tech_challenge_fase1.services;

import com.fiap.tech_challenge_fase1.dtos.UsuarioRequestDto;
import com.fiap.tech_challenge_fase1.dtos.UsuarioResponseDto;
import com.fiap.tech_challenge_fase1.repositories.UsuarioRepository;
import com.fiap.tech_challenge_fase1.services.exception.DuplicateResourceException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final CriptografiaService criptografiaService;

    public UsuarioService(UsuarioRepository usuarioRepository, CriptografiaService criptografiaService) {
        this.usuarioRepository = usuarioRepository;
        this.criptografiaService = criptografiaService;
    }

    public void saveUsuario(UsuarioRequestDto dto) {
        
        usuarioRepository.findByEmail(dto.email()).ifPresent(u -> {
            throw new DuplicateResourceException("Email já cadastrado");
        });

        usuarioRepository.findByLogin(dto.login()).ifPresent(u -> {
            throw new DuplicateResourceException("Login já cadastrado");
        });

        var usuario = UsuarioRequestDto.toEntity(dto);

        usuario.setSenha(criptografiaService.criptografar(dto.senha()));
        usuarioRepository.save(usuario);
    }

    public UsuarioResponseDto findByEmail(String email) {
        var usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return UsuarioResponseDto.toResponseDto(usuario);
        
    }




}
