package com.fiap.tech_challenge_fase1.entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Usuario {
    private Long id;
    private String nome;
    private String email;
    private String login;
    @Setter
    private String senha;
    private LocalDateTime criadoEm;
    private LocalDateTime alteradoEm;
    private Endereco endereco;
    private TipoUsuario tipoUsuario;

    public Usuario() {
        LocalDateTime agora = LocalDateTime.now();
        criadoEm = agora;
        alteradoEm = agora;
    }
}
