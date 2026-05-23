package com.auramon.model.aumon.puro;

import com.auramon.model.attack.Ataque;
import com.auramon.model.attack.AtaqueBase;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.EnumSet;

public class Torquem extends AuraMon {

    private final Ataque ataqueImpactoSismico;

    public Torquem(int nivel) {
        super(EspecieAuraMon.TORQUEM, EnumSet.of(TipoElemento.TERRA), nivel);
        this.ataqueImpactoSismico = new AtaqueBase("Impacto Sísmico", 18, 1.3);
    }

    @Override
    public Ataque getAtaquePrincipal() {
        return ataqueImpactoSismico;
    }

    @Override
    public int receberDano(int danoBruto) {
        int reduzido = (int) (danoBruto * 0.85);
        return super.receberDano(reduzido);
    }
}
