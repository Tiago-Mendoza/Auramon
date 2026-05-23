package auramon.safezone;

import auramon.aumon.AuraMon;
import auramon.enums.Alimento;
import auramon.jogador.Jogador;

public class SafeZone {

    public static String NOME = "Safe Zone Prismatica";

    public String curarCompletamente(AuraMon auraMon) {
        auraMon.curarCompletamente();
        return auraMon.getNomeExibicao() + " foi totalmente restaurado na " + NOME + "!";
    }

    public String alimentar(Jogador jogador, AuraMon auraMon, Alimento alimento) {
        if (!jogador.consumirAlimento(alimento)) {
            return "Voce nao possui " + alimento.getNome() + " no estoque.";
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
        String msgBonus = "";
        if (bonusGuilda > 0) {
            auraMon.aumentarForca(bonusGuilda / 2);
            msgBonus = " | Bonus de guilda aplicado!";
        }

        return auraMon.getNomeExibicao() + " consumiu " + alimento.getNome() + "! (+"
                + alimento.getBonusHp() + " HP, +" + alimento.getBonusNivel() + " Nv, +"
                + alimento.getBonusForca() + " Forca, +" + alimento.getBonusEstamina()
                + " Estamina)" + msgBonus;
    }
}
