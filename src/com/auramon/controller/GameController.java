package com.auramon.controller;

import com.auramon.factory.AuraMonFactory;
import com.auramon.model.aumon.AuraMon;
import com.auramon.model.enums.Alimento;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.Guilda;
import com.auramon.model.player.Jogador;
import com.auramon.model.safezone.SafeZone;
import com.auramon.service.BatalhaService;
import com.auramon.util.ConsoleUtil;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class GameController {

    private final Scanner scanner;
    private final SafeZone safeZone;
    private Jogador jogador;
    private boolean executando;

    public GameController() {
        this.scanner = new Scanner(System.in);
        this.safeZone = new SafeZone();
        this.executando = true;
    }

    public void iniciar() {
        ConsoleUtil.imprimirTitulo("AURAMON - Desperte sua Aura");
        criarPersonagem();
        while (executando) {
            exibirMenuPrincipal();
        }
        ConsoleUtil.imprimirLinha("\nObrigado por jogar AuraMon. Até a próxima aventura!");
        scanner.close();
    }

    private void criarPersonagem() {
        ConsoleUtil.imprimirLinha("Bem-vindo, Treinador! Crie seu personagem.\n");
        String nome = lerTexto("Digite seu nome: ");

        Guilda guilda = escolherGuilda();
        EspecieAuraMon especieInicial = escolherEspecieInicial();

        jogador = new Jogador(nome, guilda);
        AuraMon inicial = AuraMonFactory.criar(especieInicial, 5);
        jogador.adicionarAoTime(inicial);

        ConsoleUtil.imprimirLinha("\n>> Personagem criado com sucesso!");
        ConsoleUtil.imprimirLinha(jogador.toString());
        ConsoleUtil.imprimirLinha("AuraMon inicial: " + inicial);
        ConsoleUtil.imprimirLinha("Lema da guilda: \"" + guilda.getLema() + "\"");
        pausarComEnter();
    }

    private Guilda escolherGuilda() {
        Guilda[] guildas = Guilda.values();
        while (true) {
            ConsoleUtil.imprimirLinha("\nEscolha sua Guilda:");
            for (int i = 0; i < guildas.length; i++) {
                Guilda g = guildas[i];
                ConsoleUtil.imprimirLinha(String.format(
                        "  [%d] %s - %s",
                        i + 1,
                        g.getNome(),
                        g.getLema()
                ));
            }
            int opcao = lerInteiro("Opção: ", 1, guildas.length);
            return guildas[opcao - 1];
        }
    }

    private EspecieAuraMon escolherEspecieInicial() {
        EspecieAuraMon[] especies = EspecieAuraMon.values();
        while (true) {
            ConsoleUtil.imprimirLinha("\nEscolha seu primeiro AuraMon:");
            for (int i = 0; i < especies.length; i++) {
                EspecieAuraMon e = especies[i];
                ConsoleUtil.imprimirLinha(String.format(
                        "  [%d] %s (%s) | Elemento: %s",
                        i + 1,
                        e.getNome(),
                        e.getCategoria(),
                        e.getTiposFormatados()
                ));
            }
            int opcao = lerInteiro("Opção: ", 1, especies.length);
            return especies[opcao - 1];
        }
    }

    private void exibirMenuPrincipal() {
        ConsoleUtil.imprimirTitulo("MENU PRINCIPAL - " + jogador.getNome());
        ConsoleUtil.imprimirLinha("Guilda: " + jogador.getGuilda().getNome());
        ConsoleUtil.imprimirLinha("""
                [1] Procurar Batalha
                [2] Ir para a Safe Zone
                [3] Ver Status do Time
                [4] Sair do Jogo
                """);

        int opcao = lerInteiro("Escolha uma opção: ", 1, 4);
        switch (opcao) {
            case 1 -> iniciarBatalha();
            case 2 -> menuSafeZone();
            case 3 -> exibirStatusTime();
            case 4 -> executando = false;
            default -> ConsoleUtil.imprimirLinha("Opção inválida.");
        }
    }

    private void iniciarBatalha() {
        if (!jogador.possuiAuraMonConsciente()) {
            ConsoleUtil.imprimirLinha("Seu time está inconsciente! Visite a Safe Zone.");
            pausarComEnter();
            return;
        }

        AuraMon selvagem = AuraMonFactory.criarAleatorioSelvagem();
        BatalhaService batalha = new BatalhaService(selvagem);

        ConsoleUtil.imprimirTitulo("BATALHA!");
        ConsoleUtil.imprimirLinha(String.format(
                "Um %s selvagem apareceu! (Elemento: %s | Nv.%d)",
                selvagem.getNomeExibicao(),
                selvagem.getTiposFormatados(),
                selvagem.getNivel()
        ));

        boolean emBatalha = true;
        while (emBatalha) {
            Optional<AuraMon> ativoOpt = jogador.getAuraMonAtivo();
            if (ativoOpt.isEmpty() || !ativoOpt.get().estaConsciente()) {
                Optional<AuraMon> proximo = batalha.obterProximoConsciente(jogador);
                if (proximo.isEmpty()) {
                    ConsoleUtil.imprimirLinha("\n[X] Todos os seus AuraMons foram derrotados...");
                    emBatalha = false;
                    break;
                }
                int idx = jogador.getTime().indexOf(proximo.get());
                jogador.trocarAuraMonAtivo(idx);
                ativoOpt = jogador.getAuraMonAtivo();
            }

            AuraMon ativo = ativoOpt.get();
            ConsoleUtil.imprimirLinha(batalha.statusCombate(ativo));
            ConsoleUtil.imprimirLinha("""
                    [1] Atacar
                    [2] Curar rápido (Poção)
                    [3] Trocar de AuraMon
                    [4] Fugir
                    """);

            int opcao = lerInteiro("Ação: ", 1, 4);
            switch (opcao) {
                case 1 -> {
                    ConsoleUtil.imprimirLinha(batalha.executarAtaqueJogador(ativo));
                    if (batalha.oponenteDerrotado()) {
                        ConsoleUtil.imprimirLinha("\n[OK] Vitoria! O oponente foi derrotado!");
                        capturarAuraMonDerrotado(batalha.getOponente());
                        emBatalha = false;
                    } else if (ativo.estaConsciente()) {
                        ConsoleUtil.imprimirLinha(batalha.executarAtaqueOponente(ativo));
                        if (!ativo.estaConsciente()) {
                            ConsoleUtil.imprimirLinha(ativo.getNomeExibicao() + " desmaiou!");
                        }
                    }
                }
                case 2 -> {
                    if (!jogador.consumirPocaoRapida()) {
                        ConsoleUtil.imprimirLinha("Sem Poções Rápidas! (Restantes: 0)");
                    } else {
                        ConsoleUtil.imprimirLinha(batalha.curarComPocao(ativo));
                        ConsoleUtil.imprimirLinha("Poções restantes: " + jogador.getQuantidadePocoes());
                    }
                }
                case 3 -> trocarAuraMonEmBatalha();
                case 4 -> {
                    if (batalha.tentarFuga()) {
                        ConsoleUtil.imprimirLinha("Você fugiu com sucesso!");
                        emBatalha = false;
                    } else {
                        ConsoleUtil.imprimirLinha("Não conseguiu fugir!");
                        ConsoleUtil.imprimirLinha(batalha.executarAtaqueOponente(ativo));
                    }
                }
                default -> { }
            }
        }
        pausarComEnter();
    }

    private void capturarAuraMonDerrotado(AuraMon derrotado) {
        ConsoleUtil.imprimirLinha(jogador.capturarAuraMon(derrotado));
        ConsoleUtil.imprimirLinha(derrotado.toString());
    }

    private void trocarAuraMonEmBatalha() {
        List<AuraMon> time = jogador.getTime();
        ConsoleUtil.imprimirLinha("\nSeu time:");
        for (int i = 0; i < time.size(); i++) {
            AuraMon m = time.get(i);
            String status = m.estaConsciente() ? "OK" : "DESMAIADO";
            ConsoleUtil.imprimirLinha(String.format(
                    "  [%d] %s - %s",
                    i + 1,
                    m.getNomeExibicao(),
                    status
            ));
        }
        int indice = lerInteiro("Trocar para (número): ", 1, time.size()) - 1;
        if (jogador.trocarAuraMonAtivo(indice)) {
            ConsoleUtil.imprimirLinha("Troca realizada!");
        } else {
            ConsoleUtil.imprimirLinha("Não foi possível trocar (AuraMon desmaiado ou inválido).");
        }
    }

    private void menuSafeZone() {
        boolean naSafeZone = true;
        while (naSafeZone) {
            ConsoleUtil.imprimirTitulo(SafeZone.NOME);
            ConsoleUtil.imprimirLinha("""
                    [1] Curar AuraMon completamente
                    [2] Alimentar AuraMon
                    [3] Ver estoque de alimentos
                    [4] Voltar ao menu principal
                    """);

            int opcao = lerInteiro("Opção: ", 1, 4);
            switch (opcao) {
                case 1 -> curarNaSafeZone();
                case 2 -> alimentarNaSafeZone();
                case 3 -> exibirEstoqueAlimentos();
                case 4 -> naSafeZone = false;
                default -> { }
            }
        }
    }

    private void curarNaSafeZone() {
        AuraMon selecionado = selecionarAuraMonDoTime("Qual AuraMon curar?");
        if (selecionado != null) {
            ConsoleUtil.imprimirLinha(safeZone.curarCompletamente(selecionado));
            ConsoleUtil.imprimirLinha(selecionado.toString());
        }
        pausarComEnter();
    }

    private void alimentarNaSafeZone() {
        AuraMon selecionado = selecionarAuraMonDoTime("Qual AuraMon alimentar?");
        if (selecionado == null) {
            return;
        }

        Alimento[] alimentos = Alimento.values();
        ConsoleUtil.imprimirLinha("\nAlimentos disponíveis:");
        for (int i = 0; i < alimentos.length; i++) {
            Alimento a = alimentos[i];
            ConsoleUtil.imprimirLinha(String.format(
                    "  [%d] %s (estoque: %d) - HP+%d Nv+%d Força+%d Estamina+%d",
                    i + 1,
                    a.getNome(),
                    jogador.getQuantidadeAlimento(a),
                    a.getBonusHp(),
                    a.getBonusNivel(),
                    a.getBonusForca(),
                    a.getBonusEstamina()
            ));
        }

        int opcao = lerInteiro("Escolha o alimento: ", 1, alimentos.length);
        Alimento escolhido = alimentos[opcao - 1];
        ConsoleUtil.imprimirLinha(safeZone.alimentar(jogador, selecionado, escolhido));
        ConsoleUtil.imprimirLinha(selecionado.toString());
        pausarComEnter();
    }

    private void exibirEstoqueAlimentos() {
        ConsoleUtil.imprimirLinha("\n--- Estoque ---");
        jogador.getEstoqueAlimentos().forEach((alimento, qtd) ->
                ConsoleUtil.imprimirLinha("  " + alimento.getNome() + ": " + qtd)
        );
        ConsoleUtil.imprimirLinha("  Poção Rápida: " + jogador.getQuantidadePocoes());
        pausarComEnter();
    }

    private void exibirStatusTime() {
        ConsoleUtil.imprimirTitulo("STATUS DO TIME");
        ConsoleUtil.imprimirLinha(jogador.toString());
        List<AuraMon> time = jogador.getTime();
        for (int i = 0; i < time.size(); i++) {
            String marcador = (i == jogador.getIndiceAuraMonAtivo()) ? " >> ATIVO" : "";
            ConsoleUtil.imprimirLinha((i + 1) + ". " + time.get(i) + marcador);
        }
        pausarComEnter();
    }

    private AuraMon selecionarAuraMonDoTime(String pergunta) {
        List<AuraMon> time = jogador.getTime();
        if (time.isEmpty()) {
            ConsoleUtil.imprimirLinha("Seu time está vazio.");
            return null;
        }
        ConsoleUtil.imprimirLinha("\n" + pergunta);
        for (int i = 0; i < time.size(); i++) {
            ConsoleUtil.imprimirLinha("  [" + (i + 1) + "] " + time.get(i));
        }
        int indice = lerInteiro("Número: ", 1, time.size()) - 1;
        return time.get(indice);
    }

    private String lerTexto(String prompt) {
        ConsoleUtil.imprimirLinha(prompt);
        String texto = scanner.nextLine().trim();
        while (texto.isEmpty()) {
            ConsoleUtil.imprimirLinha("Entrada inválida. Tente novamente.");
            ConsoleUtil.imprimirLinha(prompt);
            texto = scanner.nextLine().trim();
        }
        return texto;
    }

    private int lerInteiro(String prompt, int min, int max) {
        while (true) {
            try {
                ConsoleUtil.imprimirLinha(prompt);
                int valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) {
                    return valor;
                }
                ConsoleUtil.imprimirLinha(
                        String.format("Digite um número entre %d e %d.", min, max)
                );
            } catch (InputMismatchException e) {
                ConsoleUtil.imprimirLinha("Entrada inválida! Digite apenas números.");
                scanner.nextLine();
            }
        }
    }

    private void pausarComEnter() {
        ConsoleUtil.pausar();
        scanner.nextLine();
    }
}
