package com.auramon.model.aumon.misto;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Aerojoule extends AuraMon {

    private final Ataque ataqueTempestadeIonica;

    public Aerojoule(int nivel) {
        super(EspecieAuraMon.AEROJOULE, EnumSet.of(TipoElemento.AR, TipoElemento.RAIO), nivel);
        this.ataqueTempestadeIonica = new AtaqueBase("Tempestade Iônica", 16, 1.45);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueTempestadeIonica;
    }
}
