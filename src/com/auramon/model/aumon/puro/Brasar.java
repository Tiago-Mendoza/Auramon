package com.auramon.model.aumon.puro;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Brasar extends AuraMon {

    private final Ataque ataqueChamaAscendente;

    public Brasar(int nivel) {
        super(EspecieAuraMon.BRASAR, EnumSet.of(TipoElemento.FOGO), nivel);
        this.ataqueChamaAscendente = new AtaqueBase("Chama Ascendente", 15, 1.4);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueChamaAscendente;
    }
}
