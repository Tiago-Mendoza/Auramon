package auramon.aumon.puro;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Brasar extends AuraMon {

    public Brasar(int nivel) {
        super(EspecieAuraMon.BRASAR, new TipoElemento[]{TipoElemento.FOGO}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Chama Ascendente", 15, 1.4, alvo);
    }
}
