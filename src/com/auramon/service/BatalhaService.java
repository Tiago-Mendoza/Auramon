package com.auramon.service;

import com.auramon.model.attack.Ataque;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.player.Jogador;

import java.util.Optional;
import java.util.Random;

public class BatalhaService {

    private static final Random RANDOM = new Random();
    private static final int CURA_POCAO = 35;

    private final AuraMon oponente;

    public BatalhaService(AuraMon oponente) {
        this.oponente = oponente;
    }

    public AuraMon getOponente() {
        return oponente;
    }

    public String executarAtaqueJogador(AuraMon atacante) {
        Ataque ataque = atacante.getAtaquePrincipal();
        return ataque.executar(atacante, oponente);
    }

    public String executarAtaqueOponente(AuraMon alvo) {
        Ataque ataque = oponente.getAtaquePrincipal();
        return ataque.executar(oponente, alvo);
    }

    public String curarComPocao(AuraMon alvo) {
        alvo.curarHp(CURA_POCAO);
        alvo.restaurarEstamina(10);
        return String.format(
                "Poção Rápida usada! %s recuperou %d HP.",
                alvo.getNomeExibicao(),
                CURA_POCAO
        );
    }

    public boolean oponenteDerrotado() {
        return !oponente.estaConsciente();
    }

    public Optional<AuraMon> obterProximoConsciente(Jogador jogador) {
        for (int i = 0; i < jogador.getTime().size(); i++) {
            AuraMon mon = jogador.getTime().get(i);
            if (mon.estaConsciente()) {
                return Optional.of(mon);
            }
        }
        return Optional.empty();
    }

    public boolean tentarFuga() {
        return RANDOM.nextDouble() < 0.6;
    }

    public String statusCombate(AuraMon jogadorMon) {
        return String.format(
                """

                --- COMBATE ---
                Seu %s | HP %d/%d | Estamina %d/%d
                Oponente %s | HP %d/%d
                """,
                jogadorMon.getNomeExibicao(),
                jogadorMon.getHpAtual(),
                jogadorMon.getHpMaximo(),
                jogadorMon.getEstaminaAtual(),
                jogadorMon.getEstaminaMaxima(),
                oponente.getNomeExibicao(),
                oponente.getHpAtual(),
                oponente.getHpMaximo()
        );
    }
}
