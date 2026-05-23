package auramon.aumon.puro;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Kinetix extends AuraMon {

    public Kinetix(int nivel) {
        super(EspecieAuraMon.KINETIX, new TipoElemento[]{TipoElemento.RAIO}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Surto Galvanico", 14, 1.5, alvo);
    }
}
