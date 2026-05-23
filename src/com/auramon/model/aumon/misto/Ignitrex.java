package com.auramon.model.aumon.misto;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Ignitrex extends AuraMon {

    private final Ataque ataqueMagmaDetonante;

    public Ignitrex(int nivel) {
        super(EspecieAuraMon.IGNITREX, EnumSet.of(TipoElemento.TERRA, TipoElemento.FOGO), nivel);
        this.ataqueMagmaDetonante = new AtaqueBase("Magma Detonante", 20, 1.6);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueMagmaDetonante;
    }
}
