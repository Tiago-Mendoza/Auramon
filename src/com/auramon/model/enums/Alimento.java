package com.auramon.model.enums;

public enum Alimento {
    BAGA_AURIFERA("Baga Aurífera", 25, 0, 0, 10),
    NECTAR_PRISMATICO("Néctar Prismático", 15, 1, 2, 15),
    CARNE_FLAMBOYANTE("Carne Flamboyante", 10, 0, 8, 5),
    GELO_CATALITICO("Gelo Catalítico", 5, 0, 0, 30),
    FEAST_DA_FORJA("Feast da Forja", 40, 1, 5, 20);

    private final String nome;
    private final int bonusHp;
    private final int bonusNivel;
    private final int bonusForca;
    private final int bonusEstamina;

    Alimento(String nome, int bonusHp, int bonusNivel, int bonusForca, int bonusEstamina) {
        this.nome = nome;
        this.bonusHp = bonusHp;
        this.bonusNivel = bonusNivel;
        this.bonusForca = bonusForca;
        this.bonusEstamina = bonusEstamina;
    }

    public String getNome() {
        return nome;
    }

    public int getBonusHp() {
        return bonusHp;
    }

    public int getBonusNivel() {
        return bonusNivel;
    }

    public int getBonusForca() {
        return bonusForca;
    }

    public int getBonusEstamina() {
        return bonusEstamina;
    }
}
