package auramon.service;

import auramon.aumon.AuraMon;
import auramon.jogador.Jogador;

import java.util.Random;

public class BatalhaService {

    private Random random = new Random();
    private AuraMon oponente;

    public BatalhaService(AuraMon oponente) {
        this.oponente = oponente;
    }

    public AuraMon getOponente() {
        return oponente;
    }

    public String executarAtaqueJogador(AuraMon atacante) {
        return atacante.atacar(oponente);
    }

    public String executarAtaqueOponente(AuraMon alvo) {
        return oponente.atacar(alvo);
    }

    public String curarComPocao(AuraMon alvo) {
        alvo.curarHp(35);
        alvo.restaurarEstamina(10);
        return "Pocao Rapida usada! " + alvo.getNomeExibicao() + " recuperou 35 HP.";
    }

    public boolean oponenteDerrotado() {
        return !oponente.estaConsciente();
    }

    public AuraMon obterProximoConsciente(Jogador jogador) {
        for (int i = 0; i < jogador.getTime().size(); i++) {
            AuraMon mon = jogador.getTime().get(i);
            if (mon.estaConsciente()) {
                return mon;
            }
        }
        return null;
    }

    public boolean tentarFuga() {
        double chance = random.nextDouble();
        return chance < 0.6;
    }

    public String statusCombate(AuraMon jogadorMon) {
        String texto = "\n--- COMBATE ---\n";
        texto = texto + "Seu " + jogadorMon.getNomeExibicao() + " | HP " + jogadorMon.getHpAtual()
                + "/" + jogadorMon.getHpMaximo() + " | Estamina " + jogadorMon.getEstaminaAtual()
                + "/" + jogadorMon.getEstaminaMaxima() + "\n";
        texto = texto + "Oponente " + oponente.getNomeExibicao() + " | HP " + oponente.getHpAtual()
                + "/" + oponente.getHpMaximo() + "\n";
        return texto;
    }
}
