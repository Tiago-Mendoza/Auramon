package auramon.aumon.misto;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Galeolith extends AuraMon {

    public Galeolith(int nivel) {
        super(EspecieAuraMon.GALEOLITH, new TipoElemento[]{TipoElemento.TERRA, TipoElemento.AR}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Colosso Eolico", 17, 1.35, alvo);
    }
}
