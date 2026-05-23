package com.auramon.model.aumon.misto;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Galeolith extends AuraMon {

    private final Ataque ataqueColossoEolico;

    public Galeolith(int nivel) {
        super(EspecieAuraMon.GALEOLITH, EnumSet.of(TipoElemento.TERRA, TipoElemento.AR), nivel);
        this.ataqueColossoEolico = new AtaqueBase("Colosso Eólico", 17, 1.35);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueColossoEolico;
    }
}
