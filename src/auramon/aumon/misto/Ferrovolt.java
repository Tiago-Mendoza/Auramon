package auramon.aumon.misto;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Ferrovolt extends AuraMon {

    public Ferrovolt(int nivel) {
        super(EspecieAuraMon.FERROVOLT, new TipoElemento[]{TipoElemento.TERRA, TipoElemento.RAIO}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Reator Magnetico", 19, 1.55, alvo);
    }
}
