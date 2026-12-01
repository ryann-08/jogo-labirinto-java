package org.example;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import org.example.telas.TelaMenu;
import org.example.telas.TelaFases;
import org.example.telas.TelaConfiguracoes;
import org.example.TelaJogo;

public class GamePanel extends JPanel {


    public static final int LARGURA = 760;
    public static final int ALTURA = 560;




    private static Tela telaAtual;




    public GamePanel() {
        setPreferredSize(new Dimension(LARGURA, ALTURA));
        setBackground(Color.decode("#0B1026"));
        setFocusable(true);

        // Ouvinte de teclado
        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                if (telaAtual != null) {

                    int codigoTecla = e.getKeyCode();

                    if (codigoTecla == KeyEvent.VK_ESCAPE) {
                        if (telaAtual instanceof TelaJogo) {
                            carregarTela(new TelaMenu(LARGURA, ALTURA));
                            return;
                        }
                    }

                    telaAtual.keyPressed(e);
                }
            }
        });

        // Ouvinte de cliques do mouse
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (telaAtual instanceof TelaMenu) {
                    TelaMenu menu = (TelaMenu) telaAtual;
                    String acao = menu.verificarClique(e.getX(), e.getY());

                    if (acao != null) {
                        System.out.println("Botão clicado: " + acao);

                        if (acao.equals("SAIR")) {
                            System.exit(0);
                        } else if (acao.equals("JOGAR") || acao.equals("FASES")) {
                            GamePanel.carregarTela(
                                    new TelaFases(LARGURA, ALTURA, partida)
                            );
                            System.out.println("Indo para a seleção de fases...");
                        } else if (acao.equals("CONFIGURACOES")) {
                            GamePanel.carregarTela(new TelaConfiguracoes(LARGURA, ALTURA));
                            System.out.println("Abrindo configurações...");
                        }
                        else if (telaAtual instanceof TelaJogo) {

                            TelaJogo jogo = (TelaJogo) telaAtual;

                            jogo.verificarCliquePausa(e.getX(), e.getY());
                        }
                    }
                } else if (telaAtual instanceof TelaFases) {
                    TelaFases telaFases = (TelaFases) telaAtual;
                    int escolha = telaFases.verificarClique(e.getX(), e.getY());

                    if (escolha == 0) {
                        GamePanel.carregarTela(new TelaMenu(LARGURA, ALTURA));
                        System.out.println("Voltando para o Menu Principal...");
                    } else if (escolha > 0) {
                        System.out.println("Iniciando a Fase: " + escolha);
                        GamePanel.carregarTela(
                                new TelaJogo(LARGURA, ALTURA, escolha, partida)
                        );
                    }
                } else if (telaAtual instanceof TelaConfiguracoes) {
                    TelaConfiguracoes config = (TelaConfiguracoes) telaAtual;
                    String acaoConfig = config.verificarClique(e.getX(), e.getY());

                    if ("VOLTAR".equals(acaoConfig)) {
                        GamePanel.carregarTela(new TelaMenu(LARGURA, ALTURA));
                        System.out.println("Voltando para o Menu Principal...");
                    } else if (acaoConfig != null) {
                        System.out.println("Configuração alterada: " + acaoConfig);
                    }
                }
            }
        });

        // Ouvinte de movimento do mouse
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (telaAtual instanceof TelaMenu) {
                    ((TelaMenu) telaAtual).atualizarMouse(e.getX(), e.getY());
                } else if (telaAtual instanceof TelaFases) {
                    ((TelaFases) telaAtual).atualizarMouse(e.getX(), e.getY());
                } else if (telaAtual instanceof TelaConfiguracoes) {
                    ((TelaConfiguracoes) telaAtual).atualizarMouse(e.getX(), e.getY());
                }
                else if (telaAtual instanceof TelaJogo) {

                    ((TelaJogo) telaAtual).atualizarMouse(e.getX(), e.getY());
                }
            }
        });
    }

    public static void carregarTela(Tela novaTela) {
        telaAtual = novaTela;
    }

    public void iniciarGameLoop() {
        timer.start();
    }



    private static final int FPS = 60;

    private final javax.swing.Timer timer =
            new javax.swing.Timer(1000 / FPS, e -> {
                atualizar();
                repaint();
            });

    private void atualizar() {
        if (telaAtual != null) {
            telaAtual.atualizar();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        if (telaAtual != null) {
            telaAtual.desenhar(g2d);
        }
    }
    private static final GerenciadorPartida partida = new GerenciadorPartida();

    public static GerenciadorPartida getPartida() {
        return partida;
    }
    public static void carregarFase(
            int largura,
            int altura,
            int numeroFase,
            GerenciadorPartida gerenciador) {

        try {
            TelaJogo novaTela = new TelaJogo(
                    largura,
                    altura,
                    numeroFase,
                    gerenciador
            );

            carregarTela(novaTela);

        } catch (IllegalStateException e) {

            e.printStackTrace();

            System.out.println(
                    "Não foi possível carregar a fase " + numeroFase
            );

            carregarTela(new TelaFases(largura, altura, gerenciador));
        }
    }

}