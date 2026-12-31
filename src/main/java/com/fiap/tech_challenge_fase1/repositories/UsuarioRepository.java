package com.fiap.tech_challenge_fase1.repositories;

import com.fiap.tech_challenge_fase1.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByLogin(String login);
    List<Usuario> findAll(int size, int offset);
    Integer save(Usuario usuario);
    Integer update(Usuario usuario, Long id);
    Integer delete(Long id);
}
