package auramon.factory;

import auramon.aumon.AuraMon;
import auramon.aumon.misto.Aerojoule;
import auramon.aumon.misto.Ferrovolt;
import auramon.aumon.misto.Galeolith;
import auramon.aumon.misto.Ignitrex;
import auramon.aumon.puro.Brasar;
import auramon.aumon.puro.Kinetix;
import auramon.aumon.puro.Torquem;
import auramon.aumon.puro.Zefiria;
import auramon.enums.EspecieAuraMon;

import java.util.Random;

public class AuraMonFactory {

    private static Random random = new Random();

    public static AuraMon criar(EspecieAuraMon especie, int nivel) {
        if (especie == EspecieAuraMon.BRASAR) {
            return new Brasar(nivel);
        } else if (especie == EspecieAuraMon.ZEFIRIA) {
            return new Zefiria(nivel);
        } else if (especie == EspecieAuraMon.TORQUEM) {
            return new Torquem(nivel);
        } else if (especie == EspecieAuraMon.KINETIX) {
            return new Kinetix(nivel);
        } else if (especie == EspecieAuraMon.IGNITREX) {
            return new Ignitrex(nivel);
        } else if (especie == EspecieAuraMon.AEROJOULE) {
            return new Aerojoule(nivel);
        } else if (especie == EspecieAuraMon.GALEOLITH) {
            return new Galeolith(nivel);
        } else {
            return new Ferrovolt(nivel);
        }
    }

    public static AuraMon criarAleatorioSelvagem() {
        EspecieAuraMon[] especies = EspecieAuraMon.values();
        int indice = random.nextInt(especies.length);
        EspecieAuraMon sorteada = especies[indice];
        int nivel = 3 + random.nextInt(6);
        return criar(sorteada, nivel);
    }
}
