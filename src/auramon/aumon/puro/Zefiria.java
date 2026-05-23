package auramon.aumon.puro;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Zefiria extends AuraMon {

    public Zefiria(int nivel) {
        super(EspecieAuraMon.ZEFIRIA, new TipoElemento[]{TipoElemento.AR}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Vendaval Cortante", 12, 1.2, alvo);
    }

    @Override
    public int receberDano(int danoBruto) {
        if (Math.random() < 0.15) {
            return 0;
        }
        return super.receberDano(danoBruto);
    }
}
