package com.auramon.model.player;

import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.Alimento;
import com.auramon.model.enums.Guilda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class Jogador {

    public static final int TAMANHO_MAXIMO_TIME = 6;
    public static final int POCOES_INICIAIS = 3;

    private final String nome;
    private final Guilda guilda;
    private final List<AuraMon> time;
    private final Map<Alimento, Integer> estoqueAlimentos;
    private final Map<String, Integer> itensBatalha;
    private int indiceAuraMonAtivo;

    public Jogador(String nome, Guilda guilda) {
        this.nome = Objects.requireNonNull(nome, "Nome não pode ser nulo");
        this.guilda = Objects.requireNonNull(guilda, "Guilda não pode ser nula");
        this.time = new ArrayList<>();
        this.estoqueAlimentos = new EnumMap<>(Alimento.class);
        this.itensBatalha = new HashMap<>();
        this.indiceAuraMonAtivo = 0;
        inicializarEstoques();
    }

    private void inicializarEstoques() {
        for (Alimento alimento : Alimento.values()) {
            estoqueAlimentos.put(alimento, 2);
        }
        itensBatalha.put("Poção Rápida", POCOES_INICIAIS);
    }

    public boolean temEspacoNoTime() {
        return time.size() < TAMANHO_MAXIMO_TIME;
    }

    public void adicionarAoTime(AuraMon auraMon) {
        if (!temEspacoNoTime()) {
            throw new IllegalStateException("Time já está completo (máx. " + TAMANHO_MAXIMO_TIME + ").");
        }
        time.add(Objects.requireNonNull(auraMon));
    }

    public String capturarAuraMon(AuraMon auraMon) {
        if (!temEspacoNoTime()) {
            return "Seu time esta cheio (" + TAMANHO_MAXIMO_TIME + "/" + TAMANHO_MAXIMO_TIME
                    + "). Nao foi possivel capturar " + auraMon.getNomeExibicao() + ".";
        }
        auraMon.curarCompletamente();
        adicionarAoTime(auraMon);
        return String.format(
                "%s foi capturado e entrou no seu time! (Elemento: %s | Time: %d/%d)",
                auraMon.getNomeExibicao(),
                auraMon.getTiposFormatados(),
                time.size(),
                TAMANHO_MAXIMO_TIME
        );
    }

    public Optional<AuraMon> getAuraMonAtivo() {
        if (time.isEmpty() || indiceAuraMonAtivo < 0 || indiceAuraMonAtivo >= time.size()) {
            return Optional.empty();
        }
        return Optional.of(time.get(indiceAuraMonAtivo));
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
        return estoqueAlimentos.getOrDefault(alimento, 0);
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
        return itensBatalha.getOrDefault("Poção Rápida", 0);
    }

    public boolean consumirPocaoRapida() {
        int qtd = getQuantidadePocoes();
        if (qtd <= 0) {
            return false;
        }
        itensBatalha.put("Poção Rápida", qtd - 1);
        return true;
    }

    public int calcularBonusGuilda(AuraMon auraMon) {
        return (int) auraMon.getTipos().stream()
                .filter(guilda::especializaEm)
                .count() * guilda.getBonusForca();
    }

    public String getNome() {
        return nome;
    }

    public Guilda getGuilda() {
        return guilda;
    }

    public List<AuraMon> getTime() {
        return Collections.unmodifiableList(time);
    }

    public Map<Alimento, Integer> getEstoqueAlimentos() {
        return Collections.unmodifiableMap(estoqueAlimentos);
    }

    public Map<String, Integer> getItensBatalha() {
        return Collections.unmodifiableMap(itensBatalha);
    }

    public int getIndiceAuraMonAtivo() {
        return indiceAuraMonAtivo;
    }

    public boolean possuiAuraMonConsciente() {
        return time.stream().anyMatch(AuraMon::estaConsciente);
    }

    @Override
    public String toString() {
        return String.format("%s | Guilda: %s | Time: %d AuraMon(s)", nome, guilda.getNome(), time.size());
    }
}
