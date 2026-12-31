package com.fiap.tech_challenge_fase1.repositories;

import com.fiap.tech_challenge_fase1.entities.Endereco;
import com.fiap.tech_challenge_fase1.entities.TipoUsuario;
import com.fiap.tech_challenge_fase1.entities.Usuario;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioRepositoryImp implements UsuarioRepository {

    private final JdbcClient jdbcClient;

    public UsuarioRepositoryImp(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return jdbcClient.sql("""
            SELECT
              nome,
              email,
              login,
              senha,
              tipo_usuario,
              rua,
              numero,
              cep,
              cidade,
              criado_em,
              alterado_em
            FROM
              usuarios u
            WHERE
              u.email = :email
            """)
                .param("email", email)
                .query(this::mapearUsuario)
                .optional();
    }

    @Override
    public Optional<Usuario> findByLogin(String login) {
        return jdbcClient.sql("""
            SELECT
              nome,
              email,
              login,
              senha,
              tipo_usuario,
              rua,
              numero,
              cep,
              cidade,
              criado_em,
              alterado_em
            FROM
              usuarios u
            WHERE
              u.login = :login
            """)
                .param("login", login)
                .query(this::mapearUsuario)
                .optional();
    }

    @Override
    public List<Usuario> findAll(int size, int offset) {
        return List.of();
    }

    @Override
    public Integer save(Usuario usuario) {
        String sql = """
                INSERT INTO
                  usuarios (nome, email, login, senha, tipo_usuario, rua, numero, cep, cidade, criado_em, alterado_em)
                VALUES
                  (:nome, :email, :login, :senha, :tipo_usuario, :rua, :numero, :cep, :cidade, :criado_em, :alterado_em);
                """;
        return jdbcClient.sql(sql)
                .param("nome", usuario.getNome())
                .param("email", usuario.getEmail())
                .param("login", usuario.getLogin())
                .param("senha", usuario.getSenha())
                .param("tipo_usuario", usuario.getTipoUsuario().value)
                .param("rua", usuario.getEndereco().getRua())
                .param("numero", usuario.getEndereco().getNumero())
                .param("cep", usuario.getEndereco().getCep())
                .param("cidade", usuario.getEndereco().getCidade())
                .param("criado_em", usuario.getCriadoEm())
                .param("alterado_em", usuario.getAlteradoEm())
                .update();
    }

    @Override
    public Integer update(Usuario usuario, Long id) {

        return 0;
    }

    @Override
    public Integer delete(Long id) {
        return 0;
    }

    private Usuario mapearUsuario(ResultSet rs, int rowNum) throws SQLException {

        Usuario usuario = new Usuario();

        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setLogin(rs.getString("login"));
        usuario.setSenha(rs.getString("senha"));

        usuario.setTipoUsuario(
                TipoUsuario.values()[(rs.getInt("tipo_usuario"))]
        );

        usuario.setCriadoEm(
                rs.getTimestamp("criado_em").toLocalDateTime()
        );

        usuario.setAlteradoEm(
                rs.getTimestamp("alterado_em").toLocalDateTime()
        );

        Endereco endereco = new Endereco();
        endereco.setRua(rs.getString("rua"));
        endereco.setNumero(rs.getString("numero"));
        endereco.setCep(rs.getString("cep"));
        endereco.setCidade(rs.getString("cidade"));

        usuario.setEndereco(endereco);

        return usuario;
    }
}
