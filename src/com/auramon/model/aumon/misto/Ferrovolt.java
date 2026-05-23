package com.auramon.model.aumon.misto;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Ferrovolt extends AuraMon {

    private final Ataque ataqueReatorMagnetico;

    public Ferrovolt(int nivel) {
        super(EspecieAuraMon.FERROVOLT, EnumSet.of(TipoElemento.TERRA, TipoElemento.RAIO), nivel);
        this.ataqueReatorMagnetico = new AtaqueBase("Reator Magnético", 19, 1.55);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueReatorMagnetico;
    }
}
