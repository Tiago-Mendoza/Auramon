package com.auramon.model.attack;

import com.auramon.model.aumon.AuraMon;

public class AtaqueBase implements Ataque {

    private final String nome;
    private final int custoEstamina;
    private final double multiplicadorDano;

    public AtaqueBase(String nome, int custoEstamina, double multiplicadorDano) {
        this.nome = nome;
        this.custoEstamina = custoEstamina;
        this.multiplicadorDano = multiplicadorDano;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getCustoEstamina() {
        return custoEstamina;
    }

    @Override
    public int calcularDano(AuraMon atacante) {
        return (int) Math.round(atacante.getForca() * multiplicadorDano);
    }

    @Override
    public String executar(AuraMon atacante, AuraMon alvo) {
        if (!atacante.temEstamina(custoEstamina)) {
            return atacante.getNomeExibicao() + " está exausto e não consegue usar " + nome + "!";
        }
        atacante.consumirEstamina(custoEstamina);
        int dano = calcularDano(atacante);
        int danoAplicado = alvo.receberDano(dano);
        return String.format(
                "%s usa %s! %s sofre %d de dano. (HP restante: %d/%d)",
                atacante.getNomeExibicao(),
                nome,
                alvo.getNomeExibicao(),
                danoAplicado,
                alvo.getHpAtual(),
                alvo.getHpMaximo()
        );
    }
}
