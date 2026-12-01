package org.example;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.util.List;
import java.awt.event.MouseEvent;
import java.awt.Rectangle;

import org.example.visual.Painel;
import org.example.telas.TelaPausa;
import org.example.visual.EstiloVisual;
import org.example.telas.TelaMenu;


public class TelaJogo implements Tela {

    private final int largura;
    private final int altura;
    private final int numeroFase;

    private boolean pausada = false;
    private TelaPausa telaPausa;

    private final GerenciadorPartida gerenciador;
    private Mapa mapa;
    private Posicao posicaoJogador;

    private final Font fonteHUD = new Font("SansSerif", Font.BOLD, 16);
    private static final int TAMANHO_CELULA = 32;
    private static final int OFFSET_X = 60;
    private static final int OFFSET_Y = 80;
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

        this.gerenciador = gerenciador;

        try {
            CarregadorDeFase carregador =
                    new CarregadorDeFase(new FabricaDeCoisasPadrao());

            this.mapa = carregador.carregar("fase" + numeroFase + ".txt");
            this.posicaoJogador = mapa.posicaoInicial();

            System.out.println("Fase " + numeroFase + " carregada com sucesso!");

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Falha ao carregar fase " + numeroFase, e
            );
        }
    }


    private boolean jogadorColidiuComInimigo = false;




    private void verificarColisaoInimigo() {

        List<Coisa> coisasNaPosicao = mapa.oQueTem(
                posicaoJogador.linha(),
                posicaoJogador.coluna()
        );

        boolean encontrouInimigo = false;

        for (Coisa coisa : coisasNaPosicao) {

            if (coisa instanceof Inimigo inimigo) {

                encontrouInimigo = true;

                if (!jogadorColidiuComInimigo) {

                    gerenciador.receberDano(inimigo);
                    jogadorColidiuComInimigo = true;

                    System.out.println(
                            "Jogador atingido! Vidas restantes: "
                                    + gerenciador.getVidas()
                    );

                    if (gerenciador.getVidas() <= 0) {

                        System.out.println("Game Over!");

                        gerenciador.registrarFimDePartida();

                        GamePanel.carregarTela(
                                new TelaMenu(largura, altura)
                        );

                        return;
                    }
                }

                break;
            }
        }

        if (!encontrouInimigo) {
            jogadorColidiuComInimigo = false;
        }
    }






    @Override
    public void atualizar() {
        if (pausada) {
            return;
        }
        if (mapa == null || posicaoJogador == null){
            return;
        }

        // Atualiza os inimigos e outros objetos
        for (Coisa coisa : mapa.getCoisas()) {
            if (coisa instanceof Atualizavel atualizavel) {
                atualizavel.atualizar(mapa);
            }
        }

        // Verifica colisão entre jogador e inimigos
        verificarColisaoInimigo();
    }


    @Override
    public void desenhar(Graphics2D g2d) {
        // Desenha o fundo padrão
        EstiloVisual.desenharFundo(g2d, largura, altura);

        if (mapa != null) {
            // 1. Desenha as Paredes do Labirinto
            g2d.setColor(new Color(20, 30, 60, 200));
            for (int linha = 0; linha < mapa.getLinhas(); linha++) {
                for (int coluna = 0; coluna < mapa.getColunas(); coluna++) {
                    if (mapa.ehParede(linha, coluna)) {
                        int x = OFFSET_X + (coluna * TAMANHO_CELULA);
                        int y = OFFSET_Y + (linha * TAMANHO_CELULA);
                        g2d.fillRoundRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA, 8, 8);
                    }
                }
            }

            // 2. Desenha os Objetos/Itens da Fase
            Graphics2D gMapa = (Graphics2D) g2d.create();

// Aplica o deslocamento do mapa
            gMapa.translate(OFFSET_X, OFFSET_Y);

            List<Coisa> coisas = mapa.getCoisas();

            for (Coisa coisa : coisas) {
                coisa.desenhar(gMapa);
            }

// Libera o contexto gráfico
            gMapa.dispose();

            // 3. Desenha o Jogador
            if (posicaoJogador != null) {
                int px = OFFSET_X + (posicaoJogador.coluna() * TAMANHO_CELULA);
                int py = OFFSET_Y + (posicaoJogador.linha() * TAMANHO_CELULA);
                g2d.setColor(Color.YELLOW);
                g2d.fillOval(px + 4, py + 4, TAMANHO_CELULA - 8, TAMANHO_CELULA - 8);
            }
        }

    // Atualiza e desenha o HUD
        painel.atualizar(
                gerenciador.getPontos(),
                gerenciador.getVidas(),
                numeroFase
        );

        painel.desenhar(g2d);

        if (pausada) {
            telaPausa.desenhar(g2d);
        }
    }
    private void executarOpcaoPausa() {

        String opcao = telaPausa.getOpcaoSelecionada();

        switch (opcao) {

            case "CONTINUAR":
                pausada = false;
                break;

            case "REINICIAR FASE":
                GamePanel.carregarFase(
                        largura, altura, numeroFase, gerenciador
                );
                break;

            case "VOLTAR AO MENU":
                GamePanel.carregarTela(
                        new TelaMenu(largura, altura)
                );
                break;
        }
    }





    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();

        // 1. Alterna entre jogo e pausa (NOVO CÓDIGO)
        if (tecla == KeyEvent.VK_P) {
            pausada = !pausada;
            return;
        }

        // 2. Se estiver pausado, permite apenas navegação no menu (NOVO CÓDIGO)
        if (pausada) {
            if (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) {
                telaPausa.opcaoAnterior();
            } else if (tecla == KeyEvent.VK_DOWN || tecla == KeyEvent.VK_S) {
                telaPausa.proximaOpcao();
            } else if (tecla == KeyEvent.VK_ENTER) {
                executarOpcaoPausa();
            }
            return;
        }

        // 3. Volta para o menu principal (JÁ EXISTIA NO SEU CÓDIGO)
        if (tecla == KeyEvent.VK_ESCAPE) {
            GamePanel.carregarTela(new TelaMenu(largura, altura));
            return;
        }

        // 4. Movimento do Jogador com as Setas ou W, A, S, D (SEU CÓDIGO CONTINUA AQUI)
        if (posicaoJogador != null && mapa != null) {
            int novaLinha = posicaoJogador.linha();
            int novaColuna = posicaoJogador.coluna();

            if (tecla == KeyEvent.VK_UP || tecla == KeyEvent.VK_W) {
                novaLinha--;
            } else if (tecla == KeyEvent.VK_DOWN || tecla == KeyEvent.VK_S) {
                novaLinha++;
            } else if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_A) {
                novaColuna--;
            } else if (tecla == KeyEvent.VK_RIGHT || tecla == KeyEvent.VK_D) {
                novaColuna++;
            } else {
                return;
            }

            // Impede processar novamente a posição atual
            if (novaLinha == posicaoJogador.linha() &&
                    novaColuna == posicaoJogador.coluna()) {
                return;
            }

            // Verifica se a nova posição está dentro do mapa e se não é parede
            if (novaLinha >= 0 && novaLinha < mapa.getLinhas() &&
                    novaColuna >= 0 && novaColuna < mapa.getColunas()) {

                if (!mapa.ehParede(novaLinha, novaColuna)) {
                    // Atualiza a posição do jogador
                    posicaoJogador = new Posicao(novaLinha, novaColuna);

                    // Verifica os objetos presentes na posição do jogador
                    List<Coisa> coisasNaPosicao = mapa.oQueTem(novaLinha, novaColuna);

                    for (Coisa coisa : coisasNaPosicao) {

                        // 1. Coleta de itens
                        if (coisa instanceof Coletavel) {
                            if (mapa.remover(coisa)) {
                                gerenciador.adicionarPontos(10);
                                System.out.println("Item coletado! Pontos: " + gerenciador.getPontos());
                            }
                        }

                        // 2. Dano de espinhos

                        else if (coisa instanceof Espinho espinho) {

                            gerenciador.receberDano(espinho);

                            System.out.println(
                                    "Ai! Espinho atingido. Vidas restantes: "
                                            + gerenciador.getVidas()
                            );

                            if (gerenciador.getVidas() <= 0) {

                                System.out.println("Game Over!");

                                gerenciador.registrarFimDePartida();

                                GamePanel.carregarTela(
                                        new TelaMenu(largura, altura)
                                );

                                return;
                            }
                        }


                        // 3. Saída da fase
                        else if (coisa instanceof Saida) {
                            if (mapa.pontosRestantes() > 0) {
                                System.out.println("Você ainda precisa coletar todos os itens!");
                                continue;
                            }

                            System.out.println("Fase " + numeroFase + " concluída com sucesso!");
                            gerenciador.concluirFaseAtual(numeroFase);

                            int proximaFase = numeroFase + 1;

                            if (proximaFase <= GerenciadorPartida.TOTAL_FASES) {
                                GamePanel.carregarFase(
                                        largura, altura, proximaFase, gerenciador
                                );
                            } else {
                                GamePanel.carregarTela(
                                        new TelaMenu(largura, altura)
                                );
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    public void atualizarMouse(int x, int y) {
        if (pausada) {
            telaPausa.atualizarMouse(x, y);
        }
    }

    public void verificarCliquePausa(int x, int y) {
        if (!pausada) {
            return;
        }

        String opcao = telaPausa.verificarClique(x, y);

        if (opcao != null) {
            executarOpcaoPausa();
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {
    }
}