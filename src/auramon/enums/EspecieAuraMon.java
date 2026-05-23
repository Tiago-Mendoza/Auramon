package auramon.enums;

public enum EspecieAuraMon {
    BRASAR("Brasar", "Puro", new TipoElemento[]{TipoElemento.FOGO}),
    ZEFIRIA("Zefíria", "Puro", new TipoElemento[]{TipoElemento.AR}),
    TORQUEM("Torquem", "Puro", new TipoElemento[]{TipoElemento.TERRA}),
    KINETIX("Kinetix", "Puro", new TipoElemento[]{TipoElemento.RAIO}),
    IGNITREX("Ignitrex", "Misto", new TipoElemento[]{TipoElemento.TERRA, TipoElemento.FOGO}),
    AEROJOULE("Aerojoule", "Misto", new TipoElemento[]{TipoElemento.AR, TipoElemento.RAIO}),
    GALEOLITH("Galeolith", "Misto", new TipoElemento[]{TipoElemento.TERRA, TipoElemento.AR}),
    FERROVOLT("Ferrovolt", "Misto", new TipoElemento[]{TipoElemento.TERRA, TipoElemento.RAIO});

    private String nome;
    private String categoria;
    private TipoElemento[] tipos;

    EspecieAuraMon(String nome, String categoria, TipoElemento[] tipos) {
        this.nome = nome;
        this.categoria = categoria;
        this.tipos = tipos;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public TipoElemento[] getTipos() {
        return tipos;
    }

    public String getTiposFormatados() {
        String texto = "";
        for (int i = 0; i < tipos.length; i++) {
            if (i > 0) {
                texto = texto + " + ";
            }
            texto = texto + tipos[i].getNomeExibicao();
        }
        return texto;
    }
}
