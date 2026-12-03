🎮 Labirinto SP — Jogo de Labirinto em Java

Projeto acadêmico desenvolvido em equipe utilizando Java 21, com interface gráfica construída através das bibliotecas Java Swing e AWT.

O Labirinto SP é um jogo no qual o jogador precisa explorar diferentes labirintos, coletar itens, evitar obstáculos e inimigos e encontrar a saída para avançar entre as fases.

O projeto foi desenvolvido aplicando conceitos de Programação Orientada a Objetos (POO), como encapsulamento, herança, abstração, polimorfismo e interfaces, além da utilização do padrão de projeto Factory.

---

📌 Funcionalidades

- Menu principal com opções para jogar, selecionar fases, acessar configurações e sair.
- Cinco fases com mapas e dificuldades diferentes.
- Sistema de seleção e desbloqueio progressivo das fases.
- Movimentação do personagem pelas setas do teclado ou pelas teclas WASD.
- Mecânica de movimentação contínua até encontrar uma parede ou o limite do mapa.
- Coleta de itens e sistema de pontuação.
- Obstáculos representados por espinhos.
- Inimigos com movimentação horizontal e comportamento de patrulhamento.
- Sistema de três vidas.
- Colisões com elementos perigosos.
- Invulnerabilidade temporária após colisões com inimigos.
- Tela de Game Over.
- Menu de pausa com opções para continuar, reiniciar a fase ou voltar ao menu.
- Painel de informações com fase atual, pontuação e vidas.
- Interface gráfica personalizada com temática noturna de São Paulo.

Objetivo do jogo: coletar todos os itens disponíveis no labirinto, evitar os perigos e alcançar a saída para concluir cada fase.

---

🛠️ Tecnologias utilizadas

Tecnologia| Utilização
Java 21| Linguagem principal do projeto.
Java Swing| Criação da janela e componentes gráficos.
Java AWT| Desenho de elementos, formas geométricas e tratamento de eventos.
Maven| Gerenciamento da estrutura e compilação do projeto.
IntelliJ IDEA| Ambiente de desenvolvimento.

O projeto utiliza as bibliotecas padrão do Java Swing e AWT, sem dependências externas declaradas no "pom.xml".

---

⚙️ Requisitos para execução

Para executar o projeto, é necessário possuir:

- JDK 21 instalado.
- Maven instalado para executar a compilação pelo terminal.
- IntelliJ IDEA ou outra IDE compatível com projetos Java (opcional).

---

🚀 Como executar o projeto

1. Clonar o repositório

No terminal, execute:

git clone URL_DO_REPOSITORIO

Entre na pasta principal do projeto, onde está localizado o arquivo "pom.xml".

2. Abrir no IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione a opção Open.
3. Escolha a pasta principal do projeto, que contém o "pom.xml".
4. Configure o Project SDK para Java 21.
5. Aguarde o IntelliJ reconhecer e importar as configurações do Maven.

3. Executar o jogo

Acesse o arquivo:

src/main/java/org/example/JanelaPrincipal.java

Execute o método "main()" da classe "JanelaPrincipal".

Essa é a classe responsável por inicializar a aplicação, criar a janela principal e iniciar o funcionamento do jogo.

Executar pelo terminal

Na pasta que contém o "pom.xml", utilize:

mvn clean package

Depois da compilação, execute:

java -cp target/classes org.example.JanelaPrincipal

---

🎮 Controles

Tecla| Ação
↑ ou W| Movimentar para cima.
↓ ou S| Movimentar para baixo.
← ou A| Movimentar para a esquerda.
→ ou D| Movimentar para a direita.
P| Pausar ou continuar a partida.
↑ ou W (pausa)| Selecionar opção anterior.
↓ ou S (pausa)| Selecionar próxima opção.
ENTER (pausa)| Confirmar opção selecionada.
ESC (durante a fase)| Voltar ao menu principal.
R (Game Over)| Tentar novamente.
ESC (Game Over)| Voltar ao menu principal.

Mecânica de movimentação:

O jogador utiliza um sistema de deslize. Após escolher uma direção, o personagem continua se movimentando até encontrar uma parede ou o limite do labirinto.

Durante esse movimento, novas direções são ignoradas até que o personagem pare.

---

🗺️ Sistema de fases e mapas

O jogo possui cinco fases, armazenadas em arquivos de texto (".txt").

Os arquivos ficam localizados em:

src/main/resources/fases/

Cada arquivo representa um labirinto através de uma matriz de caracteres.

As fases incluídas possuem 15 linhas e 20 colunas.

Legenda dos símbolos

Símbolo| Significado
"#"| Parede.
Espaço| Caminho livre.
"J"| Posição inicial do jogador.
"."| Item coletável.
"^"| Espinho.
"I"| Inimigo patrulheiro.
"S"| Saída da fase.

Funcionamento do carregamento

O carregamento das fases acontece através da classe "CarregadorDeFase".

Ela lê o arquivo de texto, interpreta cada caractere e identifica os elementos presentes no labirinto.

As paredes são armazenadas em uma matriz de valores booleanos, enquanto os demais elementos são criados como objetos Java através da fábrica de entidades.

Antes de construir o mapa, o carregador também verifica se o arquivo possui uma estrutura válida, incluindo:

- Linhas com a mesma quantidade de colunas.
- Símbolos permitidos.
- Exatamente uma posição inicial do jogador.
- Exatamente uma saída.

Após a leitura e validação, o resultado é um objeto "Mapa", que será utilizado durante a execução da fase.

Progressão das fases

O jogador começa com a primeira fase desbloqueada.

Para avançar, precisa coletar todos os itens disponíveis e alcançar a saída.

Ao concluir uma fase, o sistema registra sua pontuação e desbloqueia a próxima, seguindo a progressão até a quinta fase.

---

🏗️ Arquitetura e organização do projeto

O código foi dividido em pacotes para separar responsabilidades e facilitar a manutenção, compreensão e evolução do sistema.

Estrutura de diretórios

jogo-labirinto-java/
│
├── pom.xml
│
└── src/
    └── main/
        │
        ├── java/
        │   └── org/example/
        │       │
        │       ├── JanelaPrincipal.java
        │       │
        │       ├── jogo/
        │       │   ├── GamePanel.java
        │       │   └── GerenciadorPartida.java
        │       │
        │       ├── telas/
        │       │   ├── Tela.java
        │       │   ├── TelaMenu.java
        │       │   ├── TelaFases.java
        │       │   ├── TelaConfiguracoes.java
        │       │   ├── TelaJogo.java
        │       │   └── TelaPausa.java
        │       │
        │       ├── mapa/
        │       │   ├── CarregadorDeFase.java
        │       │   ├── Mapa.java
        │       │   └── Posicao.java
        │       │
        │       ├── entidades/
        │       │   ├── Coisa.java
        │       │   ├── Ponto.java
        │       │   ├── Espinho.java
        │       │   ├── Inimigo.java
        │       │   ├── InimigoPatrulha.java
        │       │   ├── Saida.java
        │       │   │
        │       │   └── comportamento/
        │       │       ├── Atualizavel.java
        │       │       ├── Coletavel.java
        │       │       └── Perigoso.java
        │       │
        │       ├── fabrica/
        │       │   ├── FabricaDeCoisas.java
        │       │   └── FabricaDeCoisasPadrao.java
        │       │
        │       └── visual/
        │           ├── Cores.java
        │           ├── EstiloVisual.java
        │           ├── Imagens.java
        │           └── Painel.java
        │
        └── resources/
            ├── fases/
            │   ├── fase1.txt
            │   ├── fase2.txt
            │   ├── fase3.txt
            │   ├── fase4.txt
            │   └── fase5.txt
            │
            └── imagens/
                └── fundo_sp.jpg

Responsabilidades dos pacotes

"jogo" — Controle da execução e gerenciamento da partida

Contém as classes responsáveis pela coordenação do funcionamento do jogo.

- "GamePanel": controla a tela atual, recebe eventos de teclado e mouse e executa o ciclo de atualização e desenho (Game Loop).
- "GerenciadorPartida": administra vidas, pontuação, histórico em memória e desbloqueio das fases.

"telas" — Interfaces e interação com o jogador

Contém as classes responsáveis pelas diferentes telas da aplicação.

- "Tela": interface que define o contrato das telas principais.
- "TelaMenu": apresenta o menu inicial.
- "TelaFases": apresenta as fases disponíveis e bloqueadas.
- "TelaConfiguracoes": controla as opções visuais de configuração.
- "TelaJogo": controla a execução da fase, movimentação, coleta, colisões e condições de conclusão.
- "TelaPausa": representa o menu de pausa exibido sobre a partida.

"mapa" — Construção e representação dos labirintos

Responsável por interpretar os arquivos de fase e armazenar as informações dos mapas.

- "CarregadorDeFase": lê e valida os arquivos ".txt".
- "Mapa": armazena as paredes e as entidades da fase, além de oferecer métodos para consultar e remover objetos.
- "Posicao": representa as coordenadas de linha e coluna utilizadas pelo jogador e pelo mapa.

"entidades" — Elementos presentes no jogo

Representa os objetos que existem dentro do labirinto.

- "Coisa": classe abstrata que fornece uma estrutura comum para as entidades.
- "Ponto": representa os itens coletáveis.
- "Espinho": representa obstáculos que causam dano.
- "Inimigo": classe abstrata que define características comuns aos inimigos.
- "InimigoPatrulha": implementa o comportamento de movimentação horizontal.
- "Saida": representa visualmente o portal de conclusão da fase.

"entidades.comportamento" — Contratos de comportamento

Define interfaces que identificam características e comportamentos das entidades.

- "Atualizavel": define objetos que precisam ser atualizados durante a execução.
- "Coletavel": identifica objetos que podem ser coletados.
- "Perigoso": define objetos que causam dano e informam a quantidade de dano.

"fabrica" — Criação das entidades

Implementa o padrão de projeto Factory.

- "FabricaDeCoisas": interface que define o contrato de criação dos objetos.
- "FabricaDeCoisasPadrao": transforma os símbolos dos arquivos das fases nas respectivas entidades Java.

"visual" — Identidade visual e elementos gráficos

Centraliza recursos utilizados na representação visual do jogo.

- "Cores": concentra a paleta de cores da aplicação.
- "EstiloVisual": reúne métodos reutilizáveis para desenhar botões, ícones, fundos e elementos gráficos.
- "Imagens": carrega e armazena imagens utilizadas pelo jogo.
- "Painel": desenha o HUD, apresentando fase, pontuação e vidas.

A classe "JanelaPrincipal", localizada diretamente em "org.example", é responsável por inicializar a janela e iniciar a aplicação.

---

🎨 Identidade visual

O projeto utiliza uma identidade visual inspirada em uma metrópole durante a noite, com destaque para a cidade de São Paulo.

O cenário utiliza uma imagem de fundo própria, acompanhada de elementos gráficos personalizados.

Entre os principais elementos visuais estão:

- Paredes com preenchimento azul-petróleo, contorno ciano e efeito de sombra.
- Personagem personalizado com detalhes em preto e branco e visor ciano.
- Itens coletáveis com aparência de núcleos de energia, preenchimento alaranjado, contorno escuro e brilho.
- Espinhos e inimigos destacados por tons avermelhados.
- Portal de saída com moldura dourada e detalhes em tons de lilás.
- Menu principal com botões personalizados, ícones e efeitos de destaque.
- Painel de informações com corações representando as vidas e pontuação da partida.

A personalização das cores é centralizada principalmente na classe "Cores.java", permitindo alterar a aparência dos elementos sem precisar modificar toda a lógica do jogo.

---

🧠 Conceitos de Programação Orientada a Objetos

Durante o desenvolvimento, foram aplicados conceitos fundamentais da Programação Orientada a Objetos.

Encapsulamento

Utilizado para proteger os atributos das classes e controlar o acesso às informações através de métodos específicos.

Herança

Permite reutilizar características de classes existentes.

Exemplo: "Ponto", "Espinho", "Saida" e "Inimigo" herdam de "Coisa", enquanto "InimigoPatrulha" herda de "Inimigo".

Abstração

Utilizada através de classes abstratas, como "Coisa" e "Inimigo", que estabelecem estruturas comuns para classes mais específicas.

Polimorfismo

Permite trabalhar com diferentes tipos de entidades através de uma referência comum, como "Coisa", executando a implementação específica de cada objeto.

Interfaces

Utilizadas para definir contratos de comportamento, como "Atualizavel", "Coletavel" e "Perigoso".

Padrão Factory

Utilizado para centralizar a criação das entidades de acordo com os símbolos encontrados nos arquivos de fase.

---

🔄 Funcionamento geral do sistema

O funcionamento do jogo segue uma sequência de comunicação entre as classes:

1. "JanelaPrincipal" inicializa a janela da aplicação.
2. "GamePanel" é criado e inicia o ciclo de atualização e desenho.
3. "TelaMenu" apresenta as opções iniciais.
4. "TelaFases" permite selecionar uma fase desbloqueada.
5. "TelaJogo" solicita o carregamento do arquivo correspondente.
6. "CarregadorDeFase" interpreta e valida o arquivo do labirinto.
7. "FabricaDeCoisasPadrao" cria as entidades de acordo com os símbolos encontrados.
8. "Mapa" armazena as paredes, os objetos e a posição inicial.
9. "TelaJogo" controla a movimentação, atualização dos inimigos, colisões, coleta de itens e conclusão da fase.
10. "GerenciadorPartida" atualiza vidas, pontuação e progresso.
11. As classes do pacote "visual" representam graficamente as informações e os elementos do jogo.

---

⚠️ Observações sobre a implementação atual

- As opções de som e música alteram seus estados visuais na tela de configurações, mas ainda não possuem integração com um sistema de reprodução de áudio.
- A pontuação, as vidas, o histórico e o desbloqueio das fases são mantidos em memória durante a execução.
- O progresso não é salvo em banco de dados ou arquivo. Ao encerrar o programa, os dados da sessão são perdidos.
- O histórico de pontuação é armazenado internamente, mas não possui uma tela própria de consulta.
- A posição e a movimentação do jogador são controladas pela "TelaJogo", utilizando a classe "Posicao". Não existe uma classe "Jogador" separada nesta versão.

---

👥 Projeto acadêmico

Projeto desenvolvido em equipe como atividade acadêmica, com o objetivo de aplicar conhecimentos de Java, Programação Orientada a Objetos, organização de projetos, desenvolvimento de interfaces gráficas e lógica de programação.

Projeto: Labirinto SP
Linguagem: Java 21
Interface gráfica: Java Swing e AWT
Gerenciador de build: Maven
