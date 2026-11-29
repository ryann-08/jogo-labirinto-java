package org.example;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.util.List;

import org.example.visual.EstiloVisual;
import org.example.telas.TelaMenu;

public class TelaJogo implements Tela {

    private final int largura;
    private final int altura;
    private final int numeroFase;

    private final GerenciadorPartida gerenciador;
    private Mapa mapa;
    private Posicao posicaoJogador;

    private final Font fonteHUD = new Font("SansSerif", Font.BOLD, 16);
    private static final int TAMANHO_CELULA = 32;
    private static final int OFFSET_X = 60;
    private static final int OFFSET_Y = 80;

    public TelaJogo(int largura, int altura, int numeroFase) {
        this.largura = largura;
        this.altura = altura;
        this.numeroFase = numeroFase;

        this.gerenciador = new GerenciadorPartida();

        try {
            CarregadorDeFase carregador = new CarregadorDeFase(new FabricaDeCoisasPadrao());
            this.mapa = carregador.carregar("fase" + numeroFase + ".txt");
            this.posicaoJogador = mapa.posicaoInicial();
            System.out.println("Fase " + numeroFase + " carregada com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erro ao carregar o arquivo da fase " + numeroFase);
        }
    }

    @Override
    public void atualizar() {
        // Lógica de atualização a cada frame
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
            List<Coisa> coisas = mapa.getCoisas();
            for (Coisa coisa : coisas) {
                coisa.desenhar(g2d);
            }

            // 3. Desenha o Jogador
            if (posicaoJogador != null) {
                int px = OFFSET_X + (posicaoJogador.coluna() * TAMANHO_CELULA);
                int py = OFFSET_Y + (posicaoJogador.linha() * TAMANHO_CELULA);
                g2d.setColor(Color.YELLOW);
                g2d.fillOval(px + 4, py + 4, TAMANHO_CELULA - 8, TAMANHO_CELULA - 8);
            }
        }

        // Desenha o HUD superior
        g2d.setFont(fonteHUD);
        g2d.setColor(Color.WHITE);
        g2d.drawString("FASE: " + numeroFase, 30, 35);
        g2d.drawString("VIDAS: " + gerenciador.getVidas(), 180, 35);
        g2d.drawString("PONTOS: " + gerenciador.getPontos(), 340, 35);
        g2d.drawString("[P] Pausar  |  [ESC] Menu", 500, 35);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_ESCAPE) {
            GamePanel.carregarTela(new TelaMenu(largura, altura));
            return;
        }

        // Movimento do Jogador com as Setas ou W, A, S, D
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
            }

            // Verifica se a nova posição está dentro do mapa e se não é parede
            if (novaLinha >= 0 && novaLinha < mapa.getLinhas() &&
                    novaColuna >= 0 && novaColuna < mapa.getColunas()) {

                if (!mapa.ehParede(novaLinha, novaColuna)) {
                    // Atualiza a posição do jogador
                    posicaoJogador = new Posicao(novaLinha, novaColuna);

                    // Verifica colisões com os itens, espinhos e saída do mapa
                    List<Coisa> coisas = mapa.getCoisas();
                    for (int i = coisas.size() - 1; i >= 0; i--) {
                        Coisa coisa = coisas.get(i);

                        // Se a coisa estiver na mesma célula onde o jogador pisou
                        if (coisa.getLinha() == novaLinha && coisa.getColuna() == novaColuna) {

                            // 1. Coleta de Itens (Pontos)
                            if (coisa instanceof Coletavel) {
                                gerenciador.adicionarPontos(10);
                                coisas.remove(i); // Remove o item para não pontuar duas vezes
                                System.out.println("Item coletado! Pontos: " + gerenciador.getPontos());
                            }
                            // 2. Dano de Espinhos
                            else if (coisa instanceof Espinho) {
                                gerenciador.perderVida();
                                System.out.println("Ai! Espinho atingido. Vidas restantes: " + gerenciador.getVidas());

                                if (gerenciador.getVidas() <= 0) {
                                    System.out.println("Game Over!");
                                    GamePanel.carregarTela(new TelaMenu(largura, altura));
                                }
                            }
                            // 3. Saída da Fase
                            else if (coisa instanceof Saida) {
                                System.out.println("Fase " + numeroFase + " concluída com sucesso!");
                                gerenciador.concluirFaseAtual(gerenciador.getPontos());

                                int proximaFase = numeroFase + 1;
                                if (proximaFase <= 5) {
                                    GamePanel.carregarTela(new TelaJogo(largura, altura, proximaFase));
                                } else {
                                    GamePanel.carregarTela(new TelaMenu(largura, altura));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}