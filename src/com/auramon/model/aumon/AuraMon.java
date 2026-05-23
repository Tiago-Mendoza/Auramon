package com.auramon.model.aumon;

import com.auramon.model.attack.Ataque;
import com.auramon.model.enums.EspecieAuraMon;
import com.auramon.model.enums.TipoElemento;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public abstract class AuraMon {

  public static final int ESTAMINA_MAXIMA_PADRAO = 100;
  public static final int HP_MAXIMO_PADRAO = 100;

  private final UUID id;
  private final EspecieAuraMon especie;
  private final Set<TipoElemento> tipos;

  private int hpAtual;
  private int hpMaximo;
  private int nivel;
  private int forca;
  private int estaminaAtual;
  private int estaminaMaxima;

  protected AuraMon(EspecieAuraMon especie, Set<TipoElemento> tipos, int nivelInicial) {
    this.id = UUID.randomUUID();
    this.especie = Objects.requireNonNull(especie);
    this.tipos = EnumSet.copyOf(tipos);
    this.nivel = Math.max(1, nivelInicial);
    this.forca = calcularForcaBase();
    this.hpMaximo = calcularHpMaximo();
    this.hpAtual = hpMaximo;
    this.estaminaMaxima = ESTAMINA_MAXIMA_PADRAO;
    this.estaminaAtual = estaminaMaxima;
  }

  protected int calcularForcaBase() {
    return 10 + (nivel * 3);
  }

  protected int calcularHpMaximo() {
    return HP_MAXIMO_PADRAO + (nivel * 8);
  }

  public abstract Ataque getAtaquePrincipal();

  public int receberDano(int danoBruto) {
    int danoEfetivo = Math.max(0, danoBruto);
    hpAtual = Math.max(0, hpAtual - danoEfetivo);
    return danoEfetivo;
  }

  public boolean estaConsciente() {
    return hpAtual > 0;
  }

  public boolean temEstamina(int custo) {
    return estaminaAtual >= custo;
  }

  public void consumirEstamina(int custo) {
    estaminaAtual = Math.max(0, estaminaAtual - custo);
  }

  public void restaurarEstamina(int quantidade) {
    estaminaAtual = Math.min(estaminaMaxima, estaminaAtual + quantidade);
  }

  public void curarHp(int quantidade) {
    hpAtual = Math.min(hpMaximo, hpAtual + quantidade);
  }

  public void curarCompletamente() {
    hpAtual = hpMaximo;
    estaminaAtual = estaminaMaxima;
  }

  public void aumentarNivel(int incremento) {
    nivel += incremento;
    hpMaximo = calcularHpMaximo();
    forca = calcularForcaBase();
    hpAtual = Math.min(hpAtual, hpMaximo);
  }

  public void aumentarForca(int incremento) {
    forca += incremento;
  }

  public void aumentarEstaminaMaxima(int incremento) {
    estaminaMaxima += incremento;
    estaminaAtual = Math.min(estaminaMaxima, estaminaAtual + incremento);
  }

  public UUID getId() {
    return id;
  }

  public EspecieAuraMon getEspecie() {
    return especie;
  }

  public String getNomeExibicao() {
    return especie.getNome();
  }

  public Set<TipoElemento> getTipos() {
    return Collections.unmodifiableSet(tipos);
  }

  public int getHpAtual() {
    return hpAtual;
  }

  public int getHpMaximo() {
    return hpMaximo;
  }

  public int getNivel() {
    return nivel;
  }

  public int getForca() {
    return forca;
  }

  public int getEstaminaAtual() {
    return estaminaAtual;
  }

  public int getEstaminaMaxima() {
    return estaminaMaxima;
  }

  public String getTiposFormatados() {
    StringBuilder sb = new StringBuilder();
    for (TipoElemento tipo : tipos) {
      if (sb.length() > 0) {
        sb.append(" + ");
      }
      sb.append(tipo.getNomeExibicao());
    }
    return sb.toString();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof AuraMon)) {
      return false;
    }
    AuraMon auraMon = (AuraMon) o;
    return Objects.equals(id, auraMon.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    return String.format(
        "%s [Nv.%d | HP: %d/%d | Força: %d | Estamina: %d/%d | Tipos: %s]",
        getNomeExibicao(),
        nivel,
        hpAtual,
        hpMaximo,
        forca,
        estaminaAtual,
        estaminaMaxima,
        getTiposFormatados()
    );
  }
}
