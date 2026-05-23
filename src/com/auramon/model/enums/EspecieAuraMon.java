package com.auramon.model.enums;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum EspecieAuraMon {
    BRASAR("Brasar", "Puro", TipoElemento.FOGO),
    ZEFIRIA("Zefíria", "Puro", TipoElemento.AR),
    TORQUEM("Torquem", "Puro", TipoElemento.TERRA),
    KINETIX("Kinetix", "Puro", TipoElemento.RAIO),
    IGNITREX("Ignitrex", "Misto", TipoElemento.TERRA, TipoElemento.FOGO),
    AEROJOULE("Aerojoule", "Misto", TipoElemento.AR, TipoElemento.RAIO),
    GALEOLITH("Galeolith", "Misto", TipoElemento.TERRA, TipoElemento.AR),
    FERROVOLT("Ferrovolt", "Misto", TipoElemento.TERRA, TipoElemento.RAIO);

    private final String nome;
    private final String categoria;
    private final Set<TipoElemento> tipos;

    EspecieAuraMon(String nome, String categoria, TipoElemento... tipos) {
        this.nome = nome;
        this.categoria = categoria;
        this.tipos = EnumSet.copyOf(Set.of(tipos));
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public Set<TipoElemento> getTipos() {
        return Collections.unmodifiableSet(tipos);
    }

    public String getTiposFormatados() {
        StringBuilder sb = new StringBuilder();
        for (TipoElemento tipo : tipos) {
            if (sb.length() > 0) {
                sb.append(" + ");
            }
            sb.append(tipo.getNomeExibicao());
        }
        return sb.toString();
    }
}
