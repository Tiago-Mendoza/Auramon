package com.auramon.util;

public final class ConsoleUtil {

    public static final String SEPARADOR = "=".repeat(50);

    private ConsoleUtil() {
    }

    public static void imprimirTitulo(String titulo) {
        System.out.println();
        System.out.println(SEPARADOR);
        System.out.println("  " + titulo);
        System.out.println(SEPARADOR);
    }

    public static void imprimirLinha(String mensagem) {
        System.out.println(mensagem);
    }

    public static void pausar() {
        System.out.println("\n[Pressione ENTER para continuar]");
    }
}
