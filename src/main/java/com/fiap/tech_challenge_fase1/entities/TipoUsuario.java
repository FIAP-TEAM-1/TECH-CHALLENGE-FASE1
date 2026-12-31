package com.fiap.tech_challenge_fase1.entities;

public enum TipoUsuario {
    ADMIN(1), CLIENTE(2);
    public final int value;
    TipoUsuario(int value) {
        this.value = value;
    }


}
