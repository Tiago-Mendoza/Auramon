package auramon.controller;

import auramon.aumon.AuraMon;
import auramon.enums.Alimento;
import auramon.enums.EspecieAuraMon;
import auramon.enums.Guilda;
import auramon.factory.AuraMonFactory;
import auramon.jogador.Jogador;
import auramon.safezone.SafeZone;
import auramon.service.BatalhaService;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class GameController {

    private Scanner scanner;
    private SafeZone safeZone;
    private Jogador jogador;
    private boolean executando;

    public GameController() {
        scanner = new Scanner(System.in);
        safeZone = new SafeZone();
        executando = true;
    }

    public void iniciar() {
        imprimirTitulo("AURAMON - Desperte sua Aura");
        criarPersonagem();
        while (executando) {
            exibirMenuPrincipal();
        }
        System.out.println("\nObrigado por jogar AuraMon. Ate a proxima aventura!");
        scanner.close();
    }

    private void imprimirTitulo(String titulo) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("  " + titulo);
        System.out.println("==================================================");
    }

    private void criarPersonagem() {
        System.out.println("Bem-vindo, Treinador! Crie seu personagem.\n");
        String nome = lerTexto("Digite seu nome: ");

        Guilda guilda = escolherGuilda();
        EspecieAuraMon especieInicial = escolherEspecieInicial();

        jogador = new Jogador(nome, guilda);
        AuraMon inicial = AuraMonFactory.criar(especieInicial, 5);
        jogador.adicionarAoTime(inicial);

        System.out.println("\n>> Personagem criado com sucesso!");
        System.out.println(jogador.toString());
        System.out.println("AuraMon inicial: " + inicial);
        System.out.println("Lema da guilda: \"" + guilda.getLema() + "\"");
        pausarComEnter();
    }

    private Guilda escolherGuilda() {
        Guilda[] guildas = Guilda.values();
        while (true) {
            System.out.println("\nEscolha sua Guilda:");
            for (int i = 0; i < guildas.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + guildas[i].getNome() + " - " + guildas[i].getLema());
            }
            int opcao = lerInteiro("Opcao: ", 1, guildas.length);
            return guildas[opcao - 1];
        }
    }

    private EspecieAuraMon escolherEspecieInicial() {
        EspecieAuraMon[] especies = EspecieAuraMon.values();
        while (true) {
            System.out.println("\nEscolha seu primeiro AuraMon:");
            for (int i = 0; i < especies.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + especies[i].getNome() + " ("
                        + especies[i].getCategoria() + ") | Elemento: " + especies[i].getTiposFormatados());
            }
            int opcao = lerInteiro("Opcao: ", 1, especies.length);
            return especies[opcao - 1];
        }
    }

    private void exibirMenuPrincipal() {
        imprimirTitulo("MENU PRINCIPAL - " + jogador.getNome());
        System.out.println("Guilda: " + jogador.getGuilda().getNome());
        System.out.println("[1] Procurar Batalha");
        System.out.println("[2] Ir para a Safe Zone");
        System.out.println("[3] Ver Status do Time");
        System.out.println("[4] Sair do Jogo");

        int opcao = lerInteiro("Escolha uma opcao: ", 1, 4);
        if (opcao == 1) {
            iniciarBatalha();
        } else if (opcao == 2) {
            menuSafeZone();
        } else if (opcao == 3) {
            exibirStatusTime();
        } else if (opcao == 4) {
            executando = false;
        }
    }

    private void iniciarBatalha() {
        if (!jogador.possuiAuraMonConsciente()) {
            System.out.println("Seu time esta inconsciente! Visite a Safe Zone.");
            pausarComEnter();
            return;
        }

        AuraMon selvagem = AuraMonFactory.criarAleatorioSelvagem();
        BatalhaService batalha = new BatalhaService(selvagem);

        imprimirTitulo("BATALHA!");
        System.out.println("Um " + selvagem.getNomeExibicao() + " selvagem apareceu! (Elemento: "
                + selvagem.getTiposFormatados() + " | Nv." + selvagem.getNivel() + ")");

        boolean emBatalha = true;
        while (emBatalha) {
            AuraMon ativo = jogador.getAuraMonAtivo();
            if (ativo == null || !ativo.estaConsciente()) {
                AuraMon proximo = batalha.obterProximoConsciente(jogador);
                if (proximo == null) {
                    System.out.println("\n[X] Todos os seus AuraMons foram derrotados...");
                    emBatalha = false;
                    break;
                }
                int idx = jogador.getTime().indexOf(proximo);
                jogador.trocarAuraMonAtivo(idx);
                ativo = jogador.getAuraMonAtivo();
            }

            System.out.println(batalha.statusCombate(ativo));
            System.out.println("[1] Atacar");
            System.out.println("[2] Curar rapido (Pocao)");
            System.out.println("[3] Trocar de AuraMon");
            System.out.println("[4] Fugir");

            int opcao = lerInteiro("Acao: ", 1, 4);
            if (opcao == 1) {
                System.out.println(batalha.executarAtaqueJogador(ativo));
                if (batalha.oponenteDerrotado()) {
                    System.out.println("\n[OK] Vitoria! O oponente foi derrotado!");
                    capturarAuraMonDerrotado(batalha.getOponente());
                    emBatalha = false;
                } else if (ativo.estaConsciente()) {
                    System.out.println(batalha.executarAtaqueOponente(ativo));
                    if (!ativo.estaConsciente()) {
                        System.out.println(ativo.getNomeExibicao() + " desmaiou!");
                    }
                }
            } else if (opcao == 2) {
                if (!jogador.consumirPocaoRapida()) {
                    System.out.println("Sem Pocoes Rapidas! (Restantes: 0)");
                } else {
                    System.out.println(batalha.curarComPocao(ativo));
                    System.out.println("Pocoes restantes: " + jogador.getQuantidadePocoes());
                }
            } else if (opcao == 3) {
                trocarAuraMonEmBatalha();
            } else if (opcao == 4) {
                if (batalha.tentarFuga()) {
                    System.out.println("Voce fugiu com sucesso!");
                    emBatalha = false;
                } else {
                    System.out.println("Nao conseguiu fugir!");
                    System.out.println(batalha.executarAtaqueOponente(ativo));
                }
            }
        }
        pausarComEnter();
    }

    private void capturarAuraMonDerrotado(AuraMon derrotado) {
        System.out.println(jogador.capturarAuraMon(derrotado));
        System.out.println(derrotado.toString());
    }

    private void trocarAuraMonEmBatalha() {
        ArrayList<AuraMon> time = jogador.getTime();
        System.out.println("\nSeu time:");
        for (int i = 0; i < time.size(); i++) {
            AuraMon m = time.get(i);
            String status = "OK";
            if (!m.estaConsciente()) {
                status = "DESMAIADO";
            }
            System.out.println("  [" + (i + 1) + "] " + m.getNomeExibicao() + " - " + status);
        }
        int indice = lerInteiro("Trocar para (numero): ", 1, time.size()) - 1;
        if (jogador.trocarAuraMonAtivo(indice)) {
            System.out.println("Troca realizada!");
        } else {
            System.out.println("Nao foi possivel trocar (AuraMon desmaiado ou invalido).");
        }
    }

    private void menuSafeZone() {
        boolean naSafeZone = true;
        while (naSafeZone) {
            imprimirTitulo(SafeZone.NOME);
            System.out.println("[1] Curar AuraMon completamente");
            System.out.println("[2] Alimentar AuraMon");
            System.out.println("[3] Ver estoque de alimentos");
            System.out.println("[4] Voltar ao menu principal");

            int opcao = lerInteiro("Opcao: ", 1, 4);
            if (opcao == 1) {
                curarNaSafeZone();
            } else if (opcao == 2) {
                alimentarNaSafeZone();
            } else if (opcao == 3) {
                exibirEstoqueAlimentos();
            } else if (opcao == 4) {
                naSafeZone = false;
            }
        }
    }

    private void curarNaSafeZone() {
        AuraMon selecionado = selecionarAuraMonDoTime("Qual AuraMon curar?");
        if (selecionado != null) {
            System.out.println(safeZone.curarCompletamente(selecionado));
            System.out.println(selecionado.toString());
        }
        pausarComEnter();
    }

    private void alimentarNaSafeZone() {
        AuraMon selecionado = selecionarAuraMonDoTime("Qual AuraMon alimentar?");
        if (selecionado == null) {
            return;
        }

        Alimento[] alimentos = Alimento.values();
        System.out.println("\nAlimentos disponiveis:");
        for (int i = 0; i < alimentos.length; i++) {
            Alimento a = alimentos[i];
            System.out.println("  [" + (i + 1) + "] " + a.getNome() + " (estoque: "
                    + jogador.getQuantidadeAlimento(a) + ") - HP+" + a.getBonusHp()
                    + " Nv+" + a.getBonusNivel() + " Forca+" + a.getBonusForca()
                    + " Estamina+" + a.getBonusEstamina());
        }

        int opcao = lerInteiro("Escolha o alimento: ", 1, alimentos.length);
        Alimento escolhido = alimentos[opcao - 1];
        System.out.println(safeZone.alimentar(jogador, selecionado, escolhido));
        System.out.println(selecionado.toString());
        pausarComEnter();
    }

    private void exibirEstoqueAlimentos() {
        System.out.println("\n--- Estoque ---");
        Alimento[] todos = Alimento.values();
        for (int i = 0; i < todos.length; i++) {
            Alimento alimento = todos[i];
            System.out.println("  " + alimento.getNome() + ": " + jogador.getQuantidadeAlimento(alimento));
        }
        System.out.println("  Pocao Rapida: " + jogador.getQuantidadePocoes());
        pausarComEnter();
    }

    private void exibirStatusTime() {
        imprimirTitulo("STATUS DO TIME");
        System.out.println(jogador.toString());
        ArrayList<AuraMon> time = jogador.getTime();
        for (int i = 0; i < time.size(); i++) {
            String marcador = "";
            if (i == jogador.getIndiceAuraMonAtivo()) {
                marcador = " >> ATIVO";
            }
            System.out.println((i + 1) + ". " + time.get(i) + marcador);
        }
        pausarComEnter();
    }

    private AuraMon selecionarAuraMonDoTime(String pergunta) {
        ArrayList<AuraMon> time = jogador.getTime();
        if (time.size() == 0) {
            System.out.println("Seu time esta vazio.");
            return null;
        }
        System.out.println("\n" + pergunta);
        for (int i = 0; i < time.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + time.get(i));
        }
        int indice = lerInteiro("Numero: ", 1, time.size()) - 1;
        return time.get(indice);
    }

    private String lerTexto(String prompt) {
        System.out.println(prompt);
        String texto = scanner.nextLine().trim();
        while (texto.length() == 0) {
            System.out.println("Entrada invalida. Tente novamente.");
            System.out.println(prompt);
            texto = scanner.nextLine().trim();
        }
        return texto;
    }

    private int lerInteiro(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.println(prompt);
                int valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um numero entre " + min + " e " + max + ".");
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida! Digite apenas numeros.");
                scanner.nextLine();
            }
        }
    }

    private void pausarComEnter() {
        System.out.println("\n[Pressione ENTER para continuar]");
        scanner.nextLine();
    }
}
