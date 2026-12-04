# 🎮 Labirinto SP

> Jogo de labirinto em **Java 21** com interface gráfica em **Swing/AWT**, inspirado em *Tomb of the Mask*.

Projeto desenvolvido em equipe como trabalho final da disciplina de **Algoritmos e Lógica de Programação**.

Em cada fase, o jogador desliza por um labirinto, coleta todos os itens, desvia de espinhos e inimigos e chega ao portal de saída para avançar.

---

## 📑 Índice

1. [Equipe](#-equipe)
2. [Inspiração](#️-inspiração)
3. [Funcionalidades](#-funcionalidades)
4. [Como executar (passo a passo)](#-como-executar-passo-a-passo)
5. [Como jogar (passo a passo)](#-como-jogar-passo-a-passo)
6. [Controles](#-controles)
7. [Fases](#️-fases)
8. [Tecnologias](#️-tecnologias)
9. [Arquitetura](#️-arquitetura)
10. [Conceitos de POO aplicados](#-conceitos-de-poo-aplicados)
11. [Limitações da versão atual](#️-limitações-da-versão-atual)
12. [Ideias para o futuro](#-ideias-para-o-futuro)

---

## 👥 Equipe

| Integrante |
|------------|
| Ryan |
| Matheus| 
| Filipe |
| Maicon |

---

## 🕹️ Inspiração

O jogo é inspirado em **Tomb of the Mask**, em que o personagem **não anda passo a passo**: ao escolher uma direção, ele desliza até bater em uma parede. Essa mecânica de deslize é o centro do Labirinto SP e transforma cada mapa em um quebra-cabeça de planejamento de trajeto.

Além da mecânica, criamos a nossa própria identidade visual: um cenário noturno inspirado em **São Paulo**, com paredes em azul-petróleo e contorno ciano, itens em forma de núcleos de energia e um portal de saída dourado.

---

## 📌 Funcionalidades

- Menu principal com **Jogar**, **Fases**, **Configurações** e **Sair**
- **5 fases** com mapas e dificuldades diferentes
- Seleção de fases com **desbloqueio progressivo**
- Movimentação por **setas** ou **WASD**, com deslize até a parede
- Coleta de itens com **sistema de pontuação**
- **Espinhos** que causam dano
- **Inimigos patrulheiros** com movimento horizontal
- **3 vidas** por tentativa
- **Invulnerabilidade temporária** (cerca de 1,5 s, com o personagem piscando) após ser atingido
- Tela de **Game Over**
- **Menu de pausa**: continuar, reiniciar a fase ou voltar ao menu
- **HUD** com fase atual, pontuação e vidas

**🎯 Objetivo:** coletar todos os itens do labirinto, evitar os perigos e alcançar a saída. A saída só conclui a fase depois que todos os itens foram coletados.

---

## 🚀 Como executar (passo a passo)

### Passo 1 — Instalar os requisitos

| Requisito | Obrigatório? | Como conferir |
|-----------|:------------:|---------------|
| **JDK 21** | Sim | `java -version` |
| **Maven** | Sim, para rodar pelo terminal | `mvn -version` |
| **IntelliJ IDEA** | Não (opcional) | — |

O comando `java -version` deve mostrar a versão **21**. Se aparecer uma versão mais antiga, instale o JDK 21 antes de continuar.

### Passo 2 — Baixar o projeto

```bash
git clone URL_DO_REPOSITORIO
cd NOME_DA_PASTA_DO_PROJETO
```

> Entre na pasta onde está o arquivo `pom.xml`.

Se preferir, clique em **Code → Download ZIP** aqui no GitHub, extraia o arquivo e abra um terminal dentro da pasta extraída.

### Passo 3 — Escolher como executar

#### Opção A: pelo terminal

1. Compile o projeto:
   ```bash
   mvn clean package
   ```
2. Execute o jogo:
   ```bash
   java -cp target/classes org.example.JanelaPrincipal
   ```

#### Opção B: pelo IntelliJ IDEA

1. Abra o IntelliJ IDEA e clique em **Open**.
2. Selecione a pasta que contém o `pom.xml`.
3. Configure o **Project SDK** para **Java 21** (`File → Project Structure → Project`).
4. Aguarde o IntelliJ importar o Maven.
5. Abra o arquivo `src/main/java/org/example/JanelaPrincipal.java`.
6. Clique no ícone verde de ▶️ ao lado do método `main()` e escolha **Run**.

### Passo 4 — Jogar

A janela do jogo (760×560) abre no **menu principal**. Siga para a próxima seção.

### Problemas comuns

| Problema | Solução |
|----------|---------|
| `release version 21 not supported` | O Maven está usando um JDK mais antigo. Instale o JDK 21 e confira com `java -version`. |
| `mvn: command not found` | O Maven não está instalado ou não está no PATH. Instale-o ou use o IntelliJ (Opção B). |
| `Could not find or load main class` | Rode o comando de execução na pasta do `pom.xml`, depois de `mvn clean package`. |

---

## 🎮 Como jogar (passo a passo)

1. No menu principal, escolha **Jogar** (ou **Fases**, para escolher uma fase desbloqueada).
2. Aperte uma direção (`↑ ↓ ← →` ou `W A S D`): o personagem **desliza** até bater em uma parede.
3. Planeje o trajeto: enquanto ele desliza, não dá para trocar de direção.
4. Passe sobre os **itens** (núcleos de energia alaranjados) para coletá-los e ganhar pontos.
5. Desvie dos **espinhos** e dos **inimigos** em vermelho. Cada contato tira uma vida, e você tem **3**.
6. Depois de coletar **todos os itens**, vá até o **portal de saída**.
7. Ao concluir a fase, a pontuação é registrada e a **próxima fase é desbloqueada**.
8. Se as vidas acabarem, aparece o **Game Over**: aperte `R` para tentar de novo.

---

## 🎮 Controles

| Tecla | Ação |
|-------|------|
| `↑` / `W` | Mover para cima |
| `↓` / `S` | Mover para baixo |
| `←` / `A` | Mover para a esquerda |
| `→` / `D` | Mover para a direita |
| `P` | Pausar / continuar |
| `↑` `↓` / `W` `S` (na pausa) | Navegar pelas opções |
| `ENTER` (na pausa) | Confirmar opção |
| `ESC` | Voltar ao menu principal |
| `R` (no Game Over) | Tentar novamente |

> **Mecânica de deslize:** depois de escolher a direção, o personagem continua até encontrar uma parede. Novas direções são ignoradas até ele parar.

---

## 🗺️ Fases

As fases ficam em `src/main/resources/fases/` (`fase1.txt` a `fase5.txt`). Cada uma é uma matriz de caracteres de **15 linhas × 20 colunas**, então dá para criar novos mapas só editando um arquivo de texto.

| Símbolo | Significado |
|:-------:|-------------|
| `#` | Parede |
| ` ` (espaço) | Caminho livre |
| `J` | Posição inicial do jogador |
| `.` | Item coletável |
| `^` | Espinho |
| `I` | Inimigo patrulheiro |
| `S` | Saída da fase |

**Exemplo (fase 1):**

```
####################
#               #  #
#            .     #
#S#  #  ^^   # #.  #
##.   # ##    ^   ##
##.         .      #
#   .  #   I# #    #
#        #         #
#   .      # ##    #
##    #     #  .  ##
#  #   .  .    .   #
#        #         #
##  ##   .     J   #
#    #  #    .     #
####################
```

### Validação dos mapas

Antes de montar o mapa, o `CarregadorDeFase` valida o arquivo:

- todas as linhas têm o mesmo número de colunas;
- só existem símbolos permitidos;
- há **exatamente um** `J` (jogador);
- há **exatamente uma** `S` (saída).

### Como criar uma nova fase

1. Copie um arquivo existente, por exemplo `fase1.txt`.
2. Edite o desenho respeitando os símbolos da tabela acima.
3. Confira se há um único `J` e uma única `S`.

---

## 🛠️ Tecnologias

| Tecnologia | Uso |
|------------|-----|
| Java 21 | Linguagem principal |
| Java Swing | Janela e componentes gráficos |
| Java AWT | Desenho 2D e eventos de teclado/mouse |
| Maven | Estrutura e compilação |
| IntelliJ IDEA | Ambiente de desenvolvimento |

Não há dependências externas: apenas as bibliotecas padrão do Java.

---

## 🏗️ Arquitetura

O código é dividido em pacotes, cada um com uma responsabilidade:

```
src/main/
├── java/org/example/
│   ├── JanelaPrincipal.java        # Ponto de entrada (main) e janela
│   ├── jogo/                       # Game loop e controle da partida
│   │   ├── GamePanel.java
│   │   └── GerenciadorPartida.java
│   ├── telas/                      # Telas do jogo
│   │   ├── Tela.java
│   │   ├── TelaMenu.java
│   │   ├── TelaFases.java
│   │   ├── TelaConfiguracoes.java
│   │   ├── TelaJogo.java
│   │   └── TelaPausa.java
│   ├── mapa/                       # Leitura e representação dos labirintos
│   │   ├── CarregadorDeFase.java
│   │   ├── Mapa.java
│   │   └── Posicao.java
│   ├── entidades/                  # Objetos do labirinto
│   │   ├── Coisa.java
│   │   ├── Ponto.java
│   │   ├── Espinho.java
│   │   ├── Inimigo.java
│   │   ├── InimigoPatrulha.java
│   │   ├── Saida.java
│   │   └── comportamento/          # Interfaces
│   │       ├── Atualizavel.java
│   │       ├── Coletavel.java
│   │       └── Perigoso.java
│   ├── fabrica/                    # Padrão Factory
│   │   ├── FabricaDeCoisas.java
│   │   └── FabricaDeCoisasPadrao.java
│   └── visual/                     # Cores, estilos, imagens e HUD
│       ├── Cores.java
│       ├── EstiloVisual.java
│       ├── Imagens.java
│       └── Painel.java
└── resources/
    ├── fases/                      # fase1.txt ... fase5.txt
    └── imagens/                    # fundo_sp.jpg
```

| Pacote | Responsabilidade |
|--------|------------------|
| `jogo` | `GamePanel` troca as telas, recebe os eventos e roda o game loop a **60 FPS**. `GerenciadorPartida` controla vidas, pontos, histórico e desbloqueio das fases. |
| `telas` | Cada tela do jogo. A `TelaJogo` cuida da movimentação, coleta, colisões e conclusão da fase. |
| `mapa` | `CarregadorDeFase` lê e valida os `.txt`; `Mapa` guarda paredes e entidades; `Posicao` representa linha e coluna. |
| `entidades` | Objetos que existem no labirinto, mais as interfaces de comportamento. |
| `fabrica` | `FabricaDeCoisasPadrao` converte cada símbolo do arquivo de fase na entidade correspondente. |
| `visual` | Paleta de cores, métodos de desenho reutilizáveis, imagens e HUD. |

### Fluxo do jogo

1. `JanelaPrincipal` cria a janela e o `GamePanel`.
2. O `GamePanel` inicia o game loop e abre a `TelaMenu`.
3. A `TelaFases` mostra as fases desbloqueadas.
4. A `TelaJogo` pede o carregamento da fase ao `CarregadorDeFase`.
5. O carregador valida o arquivo e usa a `FabricaDeCoisasPadrao` para criar as entidades.
6. O `Mapa` guarda o resultado, e a `TelaJogo` controla a partida.
7. O `GerenciadorPartida` atualiza vidas, pontuação e progresso.

---

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|----------|--------------|
| **Encapsulamento** | Atributos privados com acesso por métodos |
| **Herança** | `Ponto`, `Espinho`, `Saida` e `Inimigo` herdam de `Coisa`; `InimigoPatrulha` herda de `Inimigo` |
| **Abstração** | Classes abstratas `Coisa` e `Inimigo` |
| **Polimorfismo** | O mapa trabalha com referências `Coisa`, e cada objeto executa o próprio comportamento |
| **Interfaces** | `Atualizavel`, `Coletavel` e `Perigoso` |
| **Factory** | `FabricaDeCoisas` / `FabricaDeCoisasPadrao` criam as entidades a partir dos símbolos |

---

## ⚠️ Limitações da versão atual

- As opções de **som e música** mudam só na aparência da tela de configurações; ainda não há reprodução de áudio.
- Pontuação, vidas, histórico e desbloqueios ficam **em memória**: ao fechar o jogo, o progresso é perdido.
- O histórico de pontuação é armazenado, mas ainda não tem tela própria.
- Não existe uma classe `Jogador`; a posição do personagem é controlada pela `TelaJogo` com a classe `Posicao`.

---

## 💡 Ideias para o futuro

- Implementar som e música
- Salvar progresso em arquivo
- Criar tela de histórico de pontuações
- Adicionar novos tipos de inimigos e mais fases

---

## 📚 Projeto acadêmico

Trabalho da disciplina de **Algoritmos e Lógica de Programação**, desenvolvido por **Ryan, Matheus Filipe e Maicon**, com o objetivo de aplicar Java, Programação Orientada a Objetos, interfaces gráficas e lógica de programação em um projeto completo.
