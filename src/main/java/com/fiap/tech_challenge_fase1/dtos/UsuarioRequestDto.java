package com.fiap.tech_challenge_fase1.dtos;

import com.fiap.tech_challenge_fase1.entities.Endereco;
import com.fiap.tech_challenge_fase1.entities.TipoUsuario;
import com.fiap.tech_challenge_fase1.entities.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDto(
        @NotBlank(message = "O campo 'nome' é obrigatório")
        String nome,
        @NotBlank(message = "O campo 'email' é obrigatório")
        @Email(message = "O campo 'email' deve ser um endereço de e-mail válido")
        String email,
        @NotBlank(message = "O campo 'login' é obrigatório")
        String login,
        @NotBlank(message = "O campo 'senha' é obrigatório")
        String senha,
        @NotBlank(message = "O campo 'tipoUsuario' é obrigatório")
        String tipoUsuario,
        @NotBlank(message = "O campo 'rua' é obrigatório")
        String rua,
        @NotBlank(message = "O campo 'numero' é obrigatório")
        String numero,
        @NotBlank(message = "O campo 'cep' é obrigatório")
        @Size(min = 8, max = 8, message = "O campo 'cep' deve ter exatamente 8 caracteres")
        String cep,
        @NotBlank(message = "O campo 'cidade' é obrigatório")
        String cidade
) {
    public static Usuario toEntity(UsuarioRequestDto dto) {
        var usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setLogin(dto.login());
        usuario.setTipoUsuario(TipoUsuario.valueOf(dto.tipoUsuario()));

        var endereco = new Endereco();
        endereco.setRua(dto.rua());
        endereco.setNumero(dto.numero());
        endereco.setCep(dto.cep());
        endereco.setCidade(dto.cidade());

        usuario.setEndereco(endereco);

        return usuario;
    }
}