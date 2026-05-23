package auramon.aumon.misto;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Aerojoule extends AuraMon {

    public Aerojoule(int nivel) {
        super(EspecieAuraMon.AEROJOULE, new TipoElemento[]{TipoElemento.AR, TipoElemento.RAIO}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Tempestade Ionica", 16, 1.45, alvo);
    }
}
