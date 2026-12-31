package com.fiap.tech_challenge_fase1.dtos;

import com.fiap.tech_challenge_fase1.entities.Usuario;

public record UsuarioResponseDto(
    Long id,
    String nome,
    String email,
    String login,
    String tipoUsuario,
    String rua,
    String numero,
    String cep,
    String cidade
) {
    public static UsuarioResponseDto toResponseDto(Usuario usuario) {
        return new UsuarioResponseDto(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getLogin(),
                usuario.getTipoUsuario().name(),
                usuario.getEndereco().getRua(),
                usuario.getEndereco().getNumero(),
                usuario.getEndereco().getCep(),
                usuario.getEndereco().getCidade()
        );
    }
}
