package auramon.aumon.puro;

import auramon.aumon.AuraMon;
import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public class Torquem extends AuraMon {

    public Torquem(int nivel) {
        super(EspecieAuraMon.TORQUEM, new TipoElemento[]{TipoElemento.TERRA}, nivel);
    }

    @Override
    public String atacar(AuraMon alvo) {
        return executarAtaque("Impacto Sismico", 18, 1.3, alvo);
    }

    @Override
    public int receberDano(int danoBruto) {
        int dano = (int) (danoBruto * 0.85);
        return super.receberDano(dano);
    }
}
