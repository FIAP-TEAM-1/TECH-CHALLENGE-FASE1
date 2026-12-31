package com.fiap.tech_challenge_fase1.infra;

import com.fiap.tech_challenge_fase1.services.CriptografiaService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCrypAdapter implements CriptografiaService {
    private final PasswordEncoder passwordEncoder;

    public BCrypAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String criptografar(String valor) {
        return passwordEncoder.encode(valor);
    }

    @Override
    public boolean validar(String valor, String valorCriptografado) {
        return passwordEncoder.matches(valor, valorCriptografado);
    }
}
