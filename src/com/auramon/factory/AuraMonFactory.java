package com.auramon.factory;

import com.auramon.model.aumon.AuraMon;
import com.auramon.model.aumon.misto.Aerojoule;
import com.auramon.model.aumon.misto.Ferrovolt;
import com.auramon.model.aumon.misto.Galeolith;
import com.auramon.model.aumon.misto.Ignitrex;
import com.auramon.model.aumon.puro.Brasar;
import com.auramon.model.aumon.puro.Kinetix;
import com.auramon.model.aumon.puro.Torquem;
import com.auramon.model.aumon.puro.Zefiria;
import com.auramon.model.enums.EspecieAuraMon;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;

public final class AuraMonFactory {

    private static final Random RANDOM = new Random();
    private static final int NIVEL_PADRAO = 5;
    private static final int NIVEL_SELVAGEM_MIN = 3;
    private static final int NIVEL_SELVAGEM_MAX = 8;

    private AuraMonFactory() {

    }

    public static AuraMon criar(EspecieAuraMon especie) {
        return criar(especie, NIVEL_PADRAO);
    }

    public static AuraMon criar(EspecieAuraMon especie, int nivel) {
        return switch (especie) {
            case BRASAR -> new Brasar(nivel);
            case ZEFIRIA -> new Zefiria(nivel);
            case TORQUEM -> new Torquem(nivel);
            case KINETIX -> new Kinetix(nivel);
            case IGNITREX -> new Ignitrex(nivel);
            case AEROJOULE -> new Aerojoule(nivel);
            case GALEOLITH -> new Galeolith(nivel);
            case FERROVOLT -> new Ferrovolt(nivel);
        };
    }

    public static AuraMon criarAleatorioSelvagem() {
        EspecieAuraMon[] especies = EspecieAuraMon.values();
        EspecieAuraMon sorteada = especies[RANDOM.nextInt(especies.length)];
        int nivel = NIVEL_SELVAGEM_MIN + RANDOM.nextInt(NIVEL_SELVAGEM_MAX - NIVEL_SELVAGEM_MIN + 1);
        return criar(sorteada, nivel);
    }

    public static Set<EspecieAuraMon> listarEspecies() {
        return EnumSet.allOf(EspecieAuraMon.class);
    }
}
