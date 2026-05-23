package auramon.aumon.misto;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Ignitrex extends AuraMon {

    public Ignitrex(int nivel) {
        super(EspecieAuraMon.IGNITREX, new TipoElemento[]{TipoElemento.TERRA, TipoElemento.FOGO}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Magma Detonante", 20, 1.6, alvo);
    }
}
