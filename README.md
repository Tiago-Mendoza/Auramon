# AuraMon

Jogo de terminal inspirado em criaturas elementais, desenvolvido em **Java** como projeto acadêmico. Você cria um treinador, escolhe uma guilda, monta um time de até **6 AuraMons** e explora batalhas, capturas e a Safe Zone — tudo por menus interativos no console.

---

## Sobre o jogo

No mundo de AuraMon, treinadores canalizam energia elemental em parceiros únicos. Cada criatura possui **HP**, **nível**, **força**, **estamina** e um ou dois **elementos**. Derrotar um oponente selvagem permite **capturá-lo** para o seu time (se houver vaga).

### Fluxo principal

1. **Criação do personagem** — nome, guilda e primeiro AuraMon (com tipo elementar visível no menu).
2. **Menu principal**
   - Procurar batalha
   - Ir para a Safe Zone
   - Ver status do time
   - Sair
3. **Batalha** — atacar, usar poção, trocar de AuraMon ou fugir.
4. **Vitória** — o AuraMon derrotado é curado e entra no seu time (máx. 6).
5. **Safe Zone** — cura total e alimentação com itens que aumentam atributos.

---


### Opção 2 — Manual

```powershell
cd "caminho\para\tokyo"
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse src\com\auramon\*.java).FullName
java -Dfile.encoding=UTF-8 -cp bin com.auramon.Main
```

### Cursor / VS Code

1. Abra a pasta `tokyo` como projeto.
2. Execute `Main.java` (F5) com a configuração **AuraMon**, ou use o terminal com `run.bat`.

---

## Guildas

| Guilda | Lema | Especialidade | Bônus |
|--------|------|---------------|-------|
| Vanguarda Prismática | A luz revela o desconhecido. | Luz, Pesquisa | +5 força |
| Chama Carmesim | Força forjada no calor da batalha. | Fogo | +8 força |
| Sentinelas do Olho-Atento | Nenhuma aura escapa à nossa visão. | Ar | +6 força |
| Engrenagem Áurea | A energia que move o amanhã. | Terra, Raio | +7 força |

O bônus de guilda é aplicado na Safe Zone quando o AuraMon alimentado possui tipo compatível com a especialidade da guilda.

---

## AuraMons

| Nome | Categoria | Elemento(s) |
|------|-----------|-------------|
| Brasar | Puro | Fogo |
| Zefíria | Puro | Ar |
| Torquem | Puro | Terra |
| Kinetix | Puro | Raio |
| Ignitrex | Misto | Terra + Fogo |
| Aerojoule | Misto | Ar + Raio |
| Galeolith | Misto | Terra + Ar |
| Ferrovolt | Misto | Terra + Raio |

Cada espécie possui um ataque principal próprio (polimorfismo). Ex.: Brasar usa *Chama Ascendente*, Zefíria pode esquivar dano, Torquem reduz dano recebido.

---

## Alimentos (Safe Zone)

| Alimento | HP | Nível | Força | Estamina |
|----------|-----|-------|-------|----------|
| Baga Aurífera | +25 | — | — | +10 |
| Néctar Prismático | +15 | +1 | +2 | +15 |
| Carne Flamboyante | +10 | — | +8 | +5 |
| Gelo Catalítico | +5 | — | — | +30 |
| Feast da Forja | +40 | +1 | +5 | +20 |

Estoque inicial: 2 unidades de cada alimento e 3 Poções Rápidas para batalha.

---

## Conceitos de POO utilizados

| Conceito | Onde aparece |
|----------|----------------|
| Encapsulamento | `AuraMon`, `Jogador` — atributos privados e métodos de acesso |
| Herança | Subclasses `Brasar`, `Ignitrex`, etc. estendem `AuraMon` |
| Polimorfismo | `getAtaquePrincipal()`, `receberDano()`, interface `Ataque` |
| Classe abstrata | `AuraMon` |
| Interface | `Ataque` |
| `enum` | `Guilda`, `TipoElemento`, `Alimento`, `EspecieAuraMon` |
| Factory | `AuraMonFactory` |
| `static` / `final` | Constantes e utilitários (`ConsoleUtil`, factory) |
| `equals` / `hashCode` | `AuraMon` (identificador único por instância) |
| Collections | `List` (time), `Map` (inventário), `EnumSet` (tipos) |

---

## Dicas de jogo

- Fuja se o time estiver fraco — a fuga tem cerca de 60% de chance de sucesso.
- Troque de AuraMon em batalha se o ativo estiver com pouco HP ou estamina.
- Use a Safe Zone antes de encadear várias batalhas.
- Capture o máximo de espécies enquanto o time tiver vagas (6 slots).
- Prefira alimentar AuraMons cujo elemento combina com sua guilda para ganhar bônus extra de força.

---

## Licença e uso

Projeto acadêmico — livre para estudo, apresentação em banca e adaptação didática. Atribua os autores da sua turma/instituição ao publicar ou entregar o trabalho.

---

**AuraMon** — *Desperte sua Aura.*
