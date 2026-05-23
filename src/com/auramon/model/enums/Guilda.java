package com.auramon.model.enums;

import java.util.EnumSet;
import java.util.Set;

public enum Guilda {
    VANGUARDA_PRISMATICA(
            "Vanguarda Prismática",
            "A luz revela o desconhecido.",
            EnumSet.of(TipoElemento.LUZ, TipoElemento.PESQUISA),
            5
    ),
    CHAMA_CARMESIM(
            "Chama Carmesim",
            "Força forjada no calor da batalha.",
            EnumSet.of(TipoElemento.FOGO),
            8
    ),
    SENTINELAS_OLHO_ATENTO(
            "Sentinelas do Olho-Atento",
            "Nenhuma aura escapa à nossa visão.",
            EnumSet.of(TipoElemento.AR),
            6
    ),
    ENGENHARIA_AUREA(
            "Engrenagem Áurea",
            "A energia que move o amanhã.",
            EnumSet.of(TipoElemento.TERRA, TipoElemento.RAIO),
            7
    );

    private final String nome;
    private final String lema;
    private final Set<TipoElemento> especialidades;
    private final int bonusForca;

    Guilda(String nome, String lema, Set<TipoElemento> especialidades, int bonusForca) {
        this.nome = nome;
        this.lema = lema;
        this.especialidades = especialidades;
        this.bonusForca = bonusForca;
    }

    public String getNome() {
        return nome;
    }

    public String getLema() {
        return lema;
    }

    public Set<TipoElemento> getEspecialidades() {
        return EnumSet.copyOf(especialidades);
    }

    public int getBonusForca() {
        return bonusForca;
    }

    public boolean especializaEm(TipoElemento tipo) {
        return especialidades.contains(tipo);
    }
}
