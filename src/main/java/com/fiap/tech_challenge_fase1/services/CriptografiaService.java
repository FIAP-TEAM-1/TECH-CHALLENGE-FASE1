package com.fiap.tech_challenge_fase1.services;

public interface CriptografiaService {
    public String criptografar(String senha);
    public boolean validar(String valor, String valorCriptografado);
}
