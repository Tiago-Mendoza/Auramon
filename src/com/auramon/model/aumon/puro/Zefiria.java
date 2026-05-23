package com.auramon.model.aumon.puro;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Zefiria extends AuraMon {

    private final Ataque ataqueVendavalCortante;

    public Zefiria(int nivel) {
        super(EspecieAuraMon.ZEFIRIA, EnumSet.of(TipoElemento.AR), nivel);
        this.ataqueVendavalCortante = new AtaqueBase("Vendaval Cortante", 12, 1.2);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueVendavalCortante;
    }

    @Override
    public int receberDano(int danoBruto) {
        if (Math.random() < 0.15) {
            return 0;
        }
        return super.receberDano(danoBruto);
    }
}
