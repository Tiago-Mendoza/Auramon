package auramon.enums;

public enum Guilda {
    VANGUARDA_PRISMATICA(
            "Vanguarda Prismática",
            "A luz revela o desconhecido.",
            5,
            new TipoElemento[]{TipoElemento.LUZ, TipoElemento.PESQUISA}
    ),
    CHAMA_CARMESIM(
            "Chama Carmesim",
            "Força forjada no calor da batalha.",
            8,
            new TipoElemento[]{TipoElemento.FOGO}
    ),
    SENTINELAS_OLHO_ATENTO(
            "Sentinelas do Olho-Atento",
            "Nenhuma aura escapa à nossa visão.",
            6,
            new TipoElemento[]{TipoElemento.AR}
    ),
    ENGENHARIA_AUREA(
            "Engrenagem Áurea",
            "A energia que move o amanhã.",
            7,
            new TipoElemento[]{TipoElemento.TERRA, TipoElemento.RAIO}
    );

    private String nome;
    private String lema;
    private int bonusForca;
    private TipoElemento[] especialidades;

    Guilda(String nome, String lema, int bonusForca, TipoElemento[] especialidades) {
        this.nome = nome;
        this.lema = lema;
        this.bonusForca = bonusForca;
        this.especialidades = especialidades;
    }

    public String getNome() {
        return nome;
    }

    public String getLema() {
        return lema;
    }

    public int getBonusForca() {
        return bonusForca;
    }

    public boolean especializaEm(TipoElemento tipo) {
        for (int i = 0; i < especialidades.length; i++) {
            if (especialidades[i] == tipo) {
                return true;
            }
        }
        return false;
    }
}
