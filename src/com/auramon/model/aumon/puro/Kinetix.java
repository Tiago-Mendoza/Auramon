package com.auramon.model.aumon.puro;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Kinetix extends AuraMon {

    private final Ataque ataqueSurtoGalvanico;

    public Kinetix(int nivel) {
        super(EspecieAuraMon.KINETIX, EnumSet.of(TipoElemento.RAIO), nivel);
        this.ataqueSurtoGalvanico = new AtaqueBase("Surto Galvânico", 14, 1.5);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueSurtoGalvanico;
    }
}
