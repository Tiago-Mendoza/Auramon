package com.auramon.model.attack;

import com.auramon.model.aumon.AuraMon;

public interface Ataque {
    String getNome();
    int getCustoEstamina();
    int calcularDano(AuraMon atacante);
    String executar(AuraMon atacante, AuraMon alvo);
}
