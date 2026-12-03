
package org.example.telas;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Objects;

import org.example.entidades.Coisa;
import org.example.entidades.Espinho;
import org.example.entidades.Inimigo;
import org.example.entidades.Saida;
import org.example.entidades.comportamento.Atualizavel;
import org.example.entidades.comportamento.Coletavel;
import org.example.jogo.GamePanel;
import org.example.jogo.GerenciadorPartida;
import org.example.fabrica.FabricaDeCoisasPadrao;
import org.example.mapa.CarregadorDeFase;
import org.example.mapa.Mapa;
import org.example.mapa.Posicao;
import org.example.visual.Painel;
import org.example.visual.EstiloVisual;
import org.example.visual.Cores;
import java.awt.BasicStroke;
import java.awt.RenderingHints;


public class TelaJogo implements Tela {

    private final int largura;
    private final int altura;
    private final int numeroFase;

    private boolean pausada = false;
    private boolean gameOver = false;

    private TelaPausa telaPausa;

    private final GerenciadorPartida gerenciador;
    private Mapa mapa;
    private Posicao posicaoJogador;

    private final Font fonteHUD =
            new Font("SansSerif", Font.BOLD, 16);

    //tamanho do labirinto tanto largura quanto altura
    private static final int TAMANHO_CELULA = 32;
    private static final int OFFSET_X = 60;
    private static final int OFFSET_Y = 64;

    private static final int FRAMES_INVULNERABILIDADE = 90;
    private static final int FRAMES_POR_CASA = 4;

    private int ticksMovimento = 0;

    private int direcaoLinha = 0;
    private int direcaoColuna = 0;

    private int framesInvulnerabilidade = 0;

    // Pontuação ao entrar na fase (usada para "REINICIAR FASE").
    private final int pontosNoInicioDaFase;

    private final Painel painel;


    public TelaJogo(
            int largura,
            int altura,
            int numeroFase,
            GerenciadorPartida gerenciador) {

        this.largura = largura;
        this.altura = altura;

        this.painel = new Painel(
                new Rectangle(0, 0, largura, OFFSET_Y),
                GerenciadorPartida.VIDAS_INICIAIS
        );

        this.telaPausa = new TelaPausa(largura, altura);
        this.numeroFase = numeroFase;

        this.gerenciador = Objects.requireNonNull(
                gerenciador,
                "O gerenciador da partida não pode ser null."
        );

        this.pontosNoInicioDaFase = gerenciador.getPontos();

        try {

            CarregadorDeFase carregador =
                    new CarregadorDeFase(
                            new FabricaDeCoisasPadrao()
                    );

            this.mapa = carregador.carregar(
                    "fase" + numeroFase + ".txt"
            );

            this.posicaoJogador = mapa.posicaoInicial();

            System.out.println(
                    "Fase " + numeroFase +
                            " carregada com sucesso!"
            );

        } catch (Exception e) {

            throw new IllegalStateException(
                    "Falha ao carregar fase " + numeroFase,
                    e
            );
        }
    }


    // ==========================================
    // COLISÃO COM INIMIGOS
    // ==========================================

    private void verificarColisaoInimigo() {

        List<Coisa> coisasNaPosicao = mapa.oQueTem(
                posicaoJogador.linha(),
                posicaoJogador.coluna()
        );

        for (Coisa coisa : coisasNaPosicao) {

            if (coisa instanceof Inimigo inimigo) {

                // Verifica invulnerabilidade.
                if (framesInvulnerabilidade > 0) {
                    return;
                }

                // Aplica o dano.
                gerenciador.receberDano(inimigo);

                // Inicia invulnerabilidade.
                framesInvulnerabilidade =
                        FRAMES_INVULNERABILIDADE;

                System.out.println(
                        "Jogador atingido! Vidas restantes: "
                                + gerenciador.getVidas()
                );

                // Verifica Game Over.
                if (gerenciador.getVidas() <= 0) {

                    encerrarPartida();

                    return;
                }

                // Evita processar outros inimigos.
                return;
            }
        }
    }


    // ==========================================
    // ATUALIZAÇÃO DO JOGO
    // ==========================================

    @Override
    public void atualizar() {

        // Bloqueia atualizações durante pausa ou Game Over.
        if (pausada || gameOver) {
            return;
        }

        if (mapa == null || posicaoJogador == null) {
            return;
        }

        // Atualiza invulnerabilidade.
        if (framesInvulnerabilidade > 0) {
            framesInvulnerabilidade--;
        }

        // Atualiza inimigos e outros objetos.
        for (Coisa coisa : mapa.getCoisas()) {

            if (coisa instanceof Atualizavel atualizavel) {
                atualizavel.atualizar(mapa);
            }
        }

        // 1º checkpoint: o inimigo pode ter andado até a célula do jogador.
        verificarColisaoInimigo();

        if (gameOver) {
            return;
        }

        // Movimentação contínua do jogador.
        if (direcaoLinha != 0 || direcaoColuna != 0) {

            ticksMovimento++;

            if (ticksMovimento >= FRAMES_POR_CASA) {

                ticksMovimento = 0;

                // Interrompe se houver encerramento
                // ou transição de fase.
                if (!moverJogador()) {
                    return;
                }
                // 2º checkpoint: o jogador pode ter andado até um inimigo.
                verificarColisaoInimigo();
            }
        }

    }


    // ==========================================
    // MOVIMENTAÇÃO DO JOGADOR
    // ==========================================

    private boolean moverJogador() {

        int novaLinha =
                posicaoJogador.linha() + direcaoLinha;

        int novaColuna =
                posicaoJogador.coluna() + direcaoColuna;

        // Verifica se a próxima posição está dentro dos limites do mapa.
        if (novaLinha < 0 || novaLinha >= mapa.getLinhas()
                || novaColuna < 0 || novaColuna >= mapa.getColunas()) {

            direcaoLinha = 0;
            direcaoColuna = 0;
            return true;
        }

        // Verifica se existe uma parede na próxima posição.
        if (mapa.ehParede(novaLinha, novaColuna)) {
            direcaoLinha = 0;
            direcaoColuna = 0;
            return true;
        }

        // Atualiza a posição do jogador.
        posicaoJogador = new Posicao(novaLinha, novaColuna);

        // Se a próxima célula for parede ou estiver fora do mapa,
        // interrompe o deslize imediatamente.
        int proximaLinha = posicaoJogador.linha() + direcaoLinha;
        int proximaColuna = posicaoJogador.coluna() + direcaoColuna;

        if (mapa.ehParede(proximaLinha, proximaColuna)) {
            direcaoLinha = 0;
            direcaoColuna = 0;
        }

        // Consulta os objetos que estão na nova posição do jogador.
        List<Coisa> coisasNaPosicao =
                mapa.oQueTem(novaLinha, novaColuna);

        for (Coisa coisa : coisasNaPosicao) {

            // 1. COLETA DE ITENS.
            if (coisa instanceof Coletavel) {

                if (mapa.remover(coisa)) {
                    gerenciador.adicionarPontos(10);

                    System.out.println(
                            "Item coletado! Pontos: "
                                    + gerenciador.getPontos()
                    );
                }
            }

            // 2. DANO DE ESPINHOS.
            else if (coisa instanceof Espinho espinho) {

                gerenciador.receberDano(espinho);

                System.out.println(
                        "Ai! Espinho atingido. Vidas restantes: "
                                + gerenciador.getVidas()
                );

                if (gerenciador.getVidas() <= 0) {
                    encerrarPartida();
                    return false;
                }
            }

            // 3. SAÍDA DA FASE.
            else if (coisa instanceof Saida) {

                if (mapa.pontosRestantes() > 0) {
                    System.out.println(
                            "Você ainda precisa coletar todos os itens!"
                    );
                    continue;
                }

                System.out.println(
                        "Fase " + numeroFase +
                                " concluída com sucesso!"
                );

                gerenciador.concluirFaseAtual(numeroFase);

                int proximaFase = numeroFase + 1;

                if (proximaFase <= GerenciadorPartida.TOTAL_FASES) {
                    GamePanel.carregarFase(
                            largura,
                            altura,
                            proximaFase,
                            gerenciador
                    );
                } else {
                    GamePanel.carregarTela(
                            new TelaMenu(largura, altura)
                    );
                }

                return false;
            }
        }

        return true;
    }


    // ==========================================
    // ENCERRAMENTO DA PARTIDA
    // ==========================================

    private void encerrarPartida() {

        // Evita registrar o encerramento várias vezes.
        if (gameOver) {
            return;
        }

        gameOver = true;
        pausada = false;

        // Interrompe movimentação.
        direcaoLinha = 0;
        direcaoColuna = 0;
        ticksMovimento = 0;

        System.out.println("Game Over!");

        // Registra o fim da partida.
        gerenciador.registrarFimDePartida();
    }


    // ==========================================
    // DESENHO DO JOGO
    // ==========================================

    @Override
    public void desenhar(Graphics2D g2d) {

        // Desenha o cenário de fundo.
        EstiloVisual.desenharFundo(
                g2d,
                largura,
                altura
        );

        if (mapa != null) {

            // Cria uma cópia do contexto gráfico para desenhar as paredes.
            Graphics2D gParedes = (Graphics2D) g2d.create();

            try {
                gParedes.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                // 1. Desenha as sombras das paredes.
                gParedes.setColor(Cores.PAREDE_SOMBRA);

                for (int linha = 0; linha < mapa.getLinhas(); linha++) {
                    for (int coluna = 0; coluna < mapa.getColunas(); coluna++) {

                        if (mapa.ehParede(linha, coluna)) {
                            int x = OFFSET_X + coluna * TAMANHO_CELULA;
                            int y = OFFSET_Y + linha * TAMANHO_CELULA;

                            gParedes.fillRoundRect(
                                    x + 2,
                                    y + 3,
                                    TAMANHO_CELULA,
                                    TAMANHO_CELULA,
                                    8,
                                    8
                            );
                        }
                    }
                }

                // 2. Desenha o preenchimento azul-petróleo das paredes.
                gParedes.setColor(Cores.PAREDE_CLARA);

                for (int linha = 0; linha < mapa.getLinhas(); linha++) {
                    for (int coluna = 0; coluna < mapa.getColunas(); coluna++) {

                        if (mapa.ehParede(linha, coluna)) {
                            int x = OFFSET_X + coluna * TAMANHO_CELULA;
                            int y = OFFSET_Y + linha * TAMANHO_CELULA;

                            gParedes.fillRoundRect(
                                    x,
                                    y,
                                    TAMANHO_CELULA,
                                    TAMANHO_CELULA,
                                    8,
                                    8
                            );
                        }
                    }
                }

                // 3. Desenha o contorno ciano das paredes.
                gParedes.setColor(Cores.PAREDE_BORDA);
                gParedes.setStroke(new BasicStroke(1.2f));

                for (int linha = 0; linha < mapa.getLinhas(); linha++) {
                    for (int coluna = 0; coluna < mapa.getColunas(); coluna++) {

                        if (mapa.ehParede(linha, coluna)) {
                            int x = OFFSET_X + coluna * TAMANHO_CELULA;
                            int y = OFFSET_Y + linha * TAMANHO_CELULA;

                            gParedes.drawRoundRect(
                                    x + 1,
                                    y + 1,
                                    TAMANHO_CELULA - 2,
                                    TAMANHO_CELULA - 2,
                                    8,
                                    8
                            );
                        }
                    }
                }

            } finally {
                gParedes.dispose();
            }

            // 4. Desenha os objetos e itens do mapa.
            Graphics2D gMapa = (Graphics2D) g2d.create();

            try {
                // As entidades usam coordenadas relativas à grade do mapa.
                gMapa.translate(OFFSET_X, OFFSET_Y);

                List<Coisa> coisas = mapa.getCoisas();

                for (Coisa coisa : coisas) {
                    coisa.desenhar(gMapa);
                }

            } finally {
                gMapa.dispose();
            }

            // 5. Desenha o personagem (pisca durante a invulnerabilidade).
            boolean piscando = framesInvulnerabilidade > 0
                    && (framesInvulnerabilidade / 6) % 2 == 0;

            if (posicaoJogador != null && !piscando) {

                int px = OFFSET_X
                        + posicaoJogador.coluna() * TAMANHO_CELULA;

                int py = OFFSET_Y
                        + posicaoJogador.linha() * TAMANHO_CELULA;

                // Área de desenho do personagem: 24x24 pixels.
                int x = px + 4;
                int y = py + 4;

                Graphics2D robo = (Graphics2D) g2d.create();

                try {
                    // Suaviza os cantos e os detalhes.
                    robo.setRenderingHint(
                            RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON
                    );

                    // 1. Capacete externo preto.
                    robo.setColor(Cores.JOGADOR_CONTORNO);
                    robo.fillRoundRect(x + 1, y + 1, 22, 22, 8, 8);

                    // 2. Parte branca do personagem.
                    robo.setColor(Cores.JOGADOR_BRANCO);
                    robo.fillRoundRect(x + 4, y + 3, 16, 18, 6, 6);

                    // 3. Parte superior preta do capacete.
                    robo.setColor(Cores.JOGADOR_CONTORNO);
                    robo.fillRoundRect(x + 4, y + 3, 16, 6, 5, 5);

                    // 4. Pequenas listras brancas.
                    robo.setColor(Cores.JOGADOR_BRANCO);
                    robo.fillRect(x + 7, y + 4, 2, 4);
                    robo.fillRect(x + 11, y + 4, 2, 4);
                    robo.fillRect(x + 15, y + 4, 2, 4);

                    // 5. Visor luminoso ciano.
                    robo.setColor(Cores.JOGADOR);
                    robo.fillRoundRect(x + 5, y + 10, 14, 7, 4, 4);

                    // 6. Detalhes brancos do visor.
                    robo.setColor(Cores.JOGADOR_BRANCO);
                    robo.fillOval(x + 8, y + 12, 2, 2);
                    robo.fillOval(x + 14, y + 12, 2, 2);

                    // 7. Parte inferior branca do personagem.
                    robo.setColor(Cores.JOGADOR_BRANCO);
                    robo.fillRoundRect(x + 7, y + 18, 10, 3, 2, 2);

                    // 8. Contorno luminoso ciano.
                    robo.setColor(Cores.JOGADOR);
                    robo.setStroke(new BasicStroke(1.3f));
                    robo.drawRoundRect(x + 1, y + 1, 22, 22, 8, 8);

                } finally {
                    robo.dispose();
                }
            }
        }

        // Atualiza e desenha o HUD.
        painel.atualizar(
                gerenciador.getPontos(),
                gerenciador.getVidas(),
                numeroFase
        );

        painel.desenhar(g2d);

        // Desenha o menu de pausa.
        if (pausada) {
            telaPausa.desenhar(g2d);
        }

        // Desenha Game Over por cima de tudo.
        if (gameOver) {
            desenharGameOver(g2d);
        }
    }


    // ==========================================
    // DESENHO DA TELA DE GAME OVER
    // ==========================================

    private void desenharGameOver(Graphics2D g2d) {

        Graphics2D g = (Graphics2D) g2d.create();

        try {

            // Sobreposição escura.
            g.setColor(new Color(0, 0, 0, 210));

            g.fillRect(
                    0,
                    0,
                    largura,
                    altura
            );

            // Título.
            Font fonteTitulo =
                    new Font("SansSerif", Font.BOLD, 42);

            g.setColor(Color.WHITE);
            g.setFont(fonteTitulo);

            String titulo = "GAME OVER";

            int larguraTitulo =
                    g.getFontMetrics().stringWidth(titulo);

            g.drawString(
                    titulo,
                    (largura - larguraTitulo) / 2,
                    altura / 2 - 15
            );

            // Opções.
            Font fonteOpcoes =
                    new Font("SansSerif", Font.BOLD, 17);

            g.setFont(fonteOpcoes);

            String opcaoReiniciar =
                    "R: TENTAR NOVAMENTE";

            String opcaoMenu =
                    "ESC: VOLTAR AO MENU";

            int larguraReiniciar =
                    g.getFontMetrics().stringWidth(opcaoReiniciar);

            int larguraMenu =
                    g.getFontMetrics().stringWidth(opcaoMenu);

            g.drawString(
                    opcaoReiniciar,
                    (largura - larguraReiniciar) / 2,
                    altura / 2 + 30
            );

            g.drawString(
                    opcaoMenu,
                    (largura - larguraMenu) / 2,
                    altura / 2 + 60
            );

        } finally {
            g.dispose();
        }
    }


    // ==========================================
    // OPÇÕES DE PAUSA
    // ==========================================

    private void executarOpcaoPausa(String opcao) {

        switch (opcao) {

            case "CONTINUAR":

                pausada = false;

                break;

            case "REINICIAR FASE":

                // Restaura vidas e devolve a pontuação ao início da fase
                // (os itens voltam ao mapa, então os pontos também devem voltar).
                gerenciador.reiniciarFase(pontosNoInicioDaFase);

                GamePanel.carregarFase(
                        largura,
                        altura,
                        numeroFase,
                        gerenciador
                );

                break;

            case "VOLTAR AO MENU":

                GamePanel.carregarTela(
                        new TelaMenu(largura, altura)
                );

                break;
        }
    }


    // ==========================================
    // CONTROLES DO TECLADO
    // ==========================================

    @Override
    public void keyPressed(KeyEvent e) {

        int tecla = e.getKeyCode();

        // 1. TRATAMENTO DO GAME OVER.
        // Deve vir antes de qualquer outro comando.
        if (gameOver) {

            // Tentar novamente.
            if (tecla == KeyEvent.VK_R) {

                gerenciador.reiniciar();

                GamePanel.carregarFase(
                        largura,
                        altura,
                        numeroFase,
                        gerenciador
                );
            }

            // Voltar ao menu.
            else if (tecla == KeyEvent.VK_ESCAPE) {

                gerenciador.reiniciar();

                GamePanel.carregarTela(
                        new TelaMenu(largura, altura)
                );
            }

            return;
        }

        // 2. ALTERNAR ENTRE JOGO E PAUSA.
        if (tecla == KeyEvent.VK_P) {

            pausada = !pausada;
            // A direção NÃO é zerada: pausar/despausar não pode ser um "freio"
            // que permite trocar de direção no meio do corredor.
            return;
        }

        // 3. CONTROLES DO MENU DE PAUSA.
        if (pausada) {

            if (tecla == KeyEvent.VK_UP
                    || tecla == KeyEvent.VK_W) {

                telaPausa.opcaoAnterior();

            } else if (tecla == KeyEvent.VK_DOWN
                    || tecla == KeyEvent.VK_S) {

                telaPausa.proximaOpcao();

            } else if (tecla == KeyEvent.VK_ENTER) {

                executarOpcaoPausa(telaPausa.getOpcaoSelecionada());
            }

            return;
        }

        // 4. VOLTAR AO MENU PRINCIPAL.
        if (tecla == KeyEvent.VK_ESCAPE) {

            direcaoLinha = 0;
            direcaoColuna = 0;

            GamePanel.carregarTela(
                    new TelaMenu(largura, altura)
            );

            return;
        }

        // 5. MOVIMENTAÇÃO DO JOGADOR.

        // Mecânica de deslize: enquanto o jogador está em movimento, novas
        // direções são ignoradas. Ele só escolhe outra após parar na parede.
        if (direcaoLinha != 0 || direcaoColuna != 0) {
            return;
        }

        switch (tecla) {

            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:

                direcaoLinha = -1;
                direcaoColuna = 0;

                break;

            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:

                direcaoLinha = 1;
                direcaoColuna = 0;

                break;

            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:

                direcaoLinha = 0;
                direcaoColuna = -1;

                break;

            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:

                direcaoLinha = 0;
                direcaoColuna = 1;

                break;

            default:

                return;
        }

        // Inicia deslocamento rapidamente.
        ticksMovimento = FRAMES_POR_CASA - 1;
    }


    // ==========================================
    // CONTROLES DO MOUSE
    // ==========================================

    public void atualizarMouse(int x, int y) {

        if (pausada && !gameOver) {
            telaPausa.atualizarMouse(x, y);
        }
    }


    public void verificarCliquePausa(int x, int y) {

        if (!pausada || gameOver) {
            return;
        }

        String opcao = telaPausa.verificarClique(x, y);

        if (opcao != null) {
            executarOpcaoPausa(opcao); // executa o botao clicado nao o ultimo selecionado
        }
    }


    // ==========================================
    // LIBERAÇÃO DO TECLADO
    // ==========================================

    @Override
    public void keyReleased(KeyEvent e) {
    }

}
