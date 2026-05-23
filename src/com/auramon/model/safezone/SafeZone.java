package com.auramon.model.safezone;

import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.Alimento;
import com.auramon.model.player.Jogador;

public class SafeZone {

    public static final String NOME = "Safe Zone Prismática";

    public String curarCompletamente(AuraMon auraMon) {
        auraMon.curarCompletamente();
        return auraMon.getNomeExibicao() + " foi totalmente restaurado na " + NOME + "!";
    }

    public String alimentar(Jogador jogador, AuraMon auraMon, Alimento alimento) {
        if (!jogador.consumirAlimento(alimento)) {
            return "Você não possui " + alimento.getNome() + " no estoque.";
        }

        auraMon.curarHp(alimento.getBonusHp());
        if (alimento.getBonusNivel() > 0) {
            auraMon.aumentarNivel(alimento.getBonusNivel());
        }
        if (alimento.getBonusForca() > 0) {
            auraMon.aumentarForca(alimento.getBonusForca());
        }
        if (alimento.getBonusEstamina() > 0) {
            auraMon.restaurarEstamina(alimento.getBonusEstamina());
        }

        int bonusGuilda = jogador.calcularBonusGuilda(auraMon);
        if (bonusGuilda > 0) {
            auraMon.aumentarForca(bonusGuilda / 2);
        }

        return String.format(
                "%s consumiu %s! (+%d HP, +%d Nv, +%d Força, +%d Estamina)%s",
                auraMon.getNomeExibicao(),
                alimento.getNome(),
                alimento.getBonusHp(),
                alimento.getBonusNivel(),
                alimento.getBonusForca(),
                alimento.getBonusEstamina(),
                bonusGuilda > 0 ? " | Bônus de guilda aplicado!" : ""
        );
    }
}
