package auramon.jogador;

import auramon.aumon.AuraMon;
import auramon.enums.Alimento;
import auramon.enums.Guilda;
import auramon.enums.TipoElemento;

import java.util.ArrayList;
import java.util.HashMap;

public class Jogador {

    public static final int TAMANHO_MAXIMO_TIME = 6;

    private String nome;
    private Guilda guilda;
    private ArrayList<AuraMon> time;
    private HashMap<Alimento, Integer> estoqueAlimentos;
    private HashMap<String, Integer> itensBatalha;
    private int indiceAuraMonAtivo;

    public Jogador(String nome, Guilda guilda) {
        this.nome = nome;
        this.guilda = guilda;
        this.time = new ArrayList<>();
        this.estoqueAlimentos = new HashMap<>();
        this.itensBatalha = new HashMap<>();
        this.indiceAuraMonAtivo = 0;
        inicializarEstoques();
    }

    private void inicializarEstoques() {
        Alimento[] todos = Alimento.values();
        for (int i = 0; i < todos.length; i++) {
            estoqueAlimentos.put(todos[i], 2);
        }
        itensBatalha.put("Pocao Rapida", 3);
    }

    public boolean temEspacoNoTime() {
        return time.size() < TAMANHO_MAXIMO_TIME;
    }

    public void adicionarAoTime(AuraMon auraMon) {
        time.add(auraMon);
    }

    public String capturarAuraMon(AuraMon auraMon) {
        if (!temEspacoNoTime()) {
            return "Seu time esta cheio (" + TAMANHO_MAXIMO_TIME + "/" + TAMANHO_MAXIMO_TIME
                    + "). Nao foi possivel capturar " + auraMon.getNomeExibicao() + ".";
        }
        auraMon.curarCompletamente();
        adicionarAoTime(auraMon);
        return auraMon.getNomeExibicao() + " foi capturado e entrou no seu time! (Elemento: "
                + auraMon.getTiposFormatados() + " | Time: " + time.size() + "/" + TAMANHO_MAXIMO_TIME + ")";
    }

    public AuraMon getAuraMonAtivo() {
        if (time.size() == 0) {
            return null;
        }
        if (indiceAuraMonAtivo < 0 || indiceAuraMonAtivo >= time.size()) {
            return null;
        }
        return time.get(indiceAuraMonAtivo);
    }

    public boolean trocarAuraMonAtivo(int novoIndice) {
        if (novoIndice < 0 || novoIndice >= time.size()) {
            return false;
        }
        AuraMon candidato = time.get(novoIndice);
        if (!candidato.estaConsciente()) {
            return false;
        }
        indiceAuraMonAtivo = novoIndice;
        return true;
    }

    public int getQuantidadeAlimento(Alimento alimento) {
        if (estoqueAlimentos.containsKey(alimento)) {
            return estoqueAlimentos.get(alimento);
        }
        return 0;
    }

    public boolean consumirAlimento(Alimento alimento) {
        int qtd = getQuantidadeAlimento(alimento);
        if (qtd <= 0) {
            return false;
        }
        estoqueAlimentos.put(alimento, qtd - 1);
        return true;
    }

    public int getQuantidadePocoes() {
        if (itensBatalha.containsKey("Pocao Rapida")) {
            return itensBatalha.get("Pocao Rapida");
        }
        return 0;
    }

    public boolean consumirPocaoRapida() {
        int qtd = getQuantidadePocoes();
        if (qtd <= 0) {
            return false;
        }
        itensBatalha.put("Pocao Rapida", qtd - 1);
        return true;
    }

    public int calcularBonusGuilda(AuraMon auraMon) {
        int contagem = 0;
        TipoElemento[] tipos = auraMon.getTipos();
        for (int i = 0; i < tipos.length; i++) {
            if (guilda.especializaEm(tipos[i])) {
                contagem++;
            }
        }
        return contagem * guilda.getBonusForca();
    }

    public String getNome() {
        return nome;
    }

    public Guilda getGuilda() {
        return guilda;
    }

    public ArrayList<AuraMon> getTime() {
        return time;
    }

    public HashMap<Alimento, Integer> getEstoqueAlimentos() {
        return estoqueAlimentos;
    }

    public int getIndiceAuraMonAtivo() {
        return indiceAuraMonAtivo;
    }

    public boolean possuiAuraMonConsciente() {
        for (int i = 0; i < time.size(); i++) {
            if (time.get(i).estaConsciente()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return nome + " | Guilda: " + guilda.getNome() + " | Time: " + time.size() + " AuraMon(s)";
    }
}
