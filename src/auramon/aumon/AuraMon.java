package auramon.aumon;

import auramon.enums.EspecieAuraMon;
import auramon.enums.TipoElemento;

public abstract class AuraMon {

    private static int contadorId = 1;

    private int id;
    private EspecieAuraMon especie;
    private TipoElemento[] tipos;

    private int hpAtual;
    private int hpMaximo;
    private int nivel;
    private int forca;
    private int estaminaAtual;
    private int estaminaMaxima;

    public AuraMon(EspecieAuraMon especie, TipoElemento[] tipos, int nivelInicial) {
        this.id = contadorId;
        contadorId++;
        this.especie = especie;
        this.tipos = tipos;
        if (nivelInicial < 1) {
            this.nivel = 1;
        } else {
            this.nivel = nivelInicial;
        }
        this.forca = calcularForcaBase();
        this.hpMaximo = calcularHpMaximo();
        this.hpAtual = hpMaximo;
        this.estaminaMaxima = 100;
        this.estaminaAtual = estaminaMaxima;
    }

    protected int calcularForcaBase() {
        return 10 + (nivel * 3);
    }

    protected int calcularHpMaximo() {
        return 100 + (nivel * 8);
    }

    public abstract String atacar(AuraMon alvo);

    protected String executarAtaque(String nomeAtaque, int custoEstamina, double multiplicador, AuraMon alvo) {
        if (estaminaAtual < custoEstamina) {
            return getNomeExibicao() + " esta exausto e nao consegue usar " + nomeAtaque + "!";
        }
        estaminaAtual = estaminaAtual - custoEstamina;
        int dano = (int) (forca * multiplicador);
        int danoAplicado = alvo.receberDano(dano);
        return getNomeExibicao() + " usa " + nomeAtaque + "! "
                + alvo.getNomeExibicao() + " sofre " + danoAplicado + " de dano. (HP restante: "
                + alvo.getHpAtual() + "/" + alvo.getHpMaximo() + ")";
    }

    public int receberDano(int danoBruto) {
        int dano = danoBruto;
        if (dano < 0) {
            dano = 0;
        }
        hpAtual = hpAtual - dano;
        if (hpAtual < 0) {
            hpAtual = 0;
        }
        return dano;
    }

    public boolean estaConsciente() {
        return hpAtual > 0;
    }

    public void consumirEstamina(int custo) {
        estaminaAtual = estaminaAtual - custo;
        if (estaminaAtual < 0) {
            estaminaAtual = 0;
        }
    }

    public void restaurarEstamina(int quantidade) {
        estaminaAtual = estaminaAtual + quantidade;
        if (estaminaAtual > estaminaMaxima) {
            estaminaAtual = estaminaMaxima;
        }
    }

    public void curarHp(int quantidade) {
        hpAtual = hpAtual + quantidade;
        if (hpAtual > hpMaximo) {
            hpAtual = hpMaximo;
        }
    }

    public void curarCompletamente() {
        hpAtual = hpMaximo;
        estaminaAtual = estaminaMaxima;
    }

    public void aumentarNivel(int incremento) {
        nivel = nivel + incremento;
        hpMaximo = calcularHpMaximo();
        forca = calcularForcaBase();
        if (hpAtual > hpMaximo) {
            hpAtual = hpMaximo;
        }
    }

    public void aumentarForca(int incremento) {
        forca = forca + incremento;
    }

    public int getId() {
        return id;
    }

    public EspecieAuraMon getEspecie() {
        return especie;
    }

    public String getNomeExibicao() {
        return especie.getNome();
    }

    public TipoElemento[] getTipos() {
        return tipos;
    }

    public int getHpAtual() {
        return hpAtual;
    }

    public int getHpMaximo() {
        return hpMaximo;
    }

    public int getNivel() {
        return nivel;
    }

    public int getForca() {
        return forca;
    }

    public int getEstaminaAtual() {
        return estaminaAtual;
    }

    public int getEstaminaMaxima() {
        return estaminaMaxima;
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

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof AuraMon) {
            AuraMon outro = (AuraMon) obj;
            return this.id == outro.id;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public String toString() {
        return getNomeExibicao() + " [Nv." + nivel + " | HP: " + hpAtual + "/" + hpMaximo
                + " | Forca: " + forca + " | Estamina: " + estaminaAtual + "/" + estaminaMaxima
                + " | Tipos: " + getTiposFormatados() + "]";
    }
}
