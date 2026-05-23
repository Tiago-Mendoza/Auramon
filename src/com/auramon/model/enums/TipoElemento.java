package com.auramon.model.enums;

public enum TipoElemento {
    FOGO("Fogo"),
    AR("Ar"),
    TERRA("Terra"),
    RAIO("Raio"),
    LUZ("Luz"),
    PESQUISA("Pesquisa");

    private final String nomeExibicao;

    TipoElemento(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }
}
