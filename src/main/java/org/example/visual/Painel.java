package org.example.visual;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Objects;


import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.RenderingHints;


public class Painel {

    private final Rectangle area;
    private final int vidasMaximas;

    private int pontos;
    private int vidas;
    private int fase;

    // Definindo a fonte
    private static final Font FONTE = new Font("Sanserif",Font.BOLD, 20);
    // Distancia do texto ate a borda
    private static final int MARGEM = 20;
    // Afasta a Barra Da moldura do fundo
    private static final int RECUO = 4;


    private static final int ESPACO_CORACOES = 8;


    public Painel(Rectangle area, int vidasMaximas) {
        Objects.requireNonNull(area, "A área do painel não pode ser null.");


        if (vidasMaximas <= 0) {
            throw new IllegalArgumentException(
                    "O número máximo de vidas deve ser maior que zero.");
        }

        this.area = new Rectangle(area);   // cópia defensiva
        this.vidasMaximas = vidasMaximas;
        this.vidas = vidasMaximas;
        this.fase = 1;
    }

    // Chamado pelo núcleo; o Painel só exibe, não decide regras.
    public void atualizar(int pontos, int vidas, int fase) {
        this.pontos = Math.max(0, pontos);
        this.vidas = Math.max(0, Math.min(vidas, vidasMaximas));
        this.fase = Math.max(1, fase);
    }

    public void desenhar(Graphics2D g) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int x = area.x + RECUO;
            int y = area.y + RECUO;
            int largura = area.width - 2 * RECUO;
            int altura =  area.height - 2 * RECUO;

            g2.setColor(Cores.FUNDO_LABIRINTO);
            g2.fillRoundRect(x, y, largura, altura, 14, 14);
            g2.setColor(Cores.BORDA_TELA);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(x, y, largura, altura, 14, 14);

            g2.setFont(FONTE);
            FontMetrics fm = g2.getFontMetrics();
            int yTexto = y + (altura - fm.getHeight()) / 2 + fm.getAscent();

            g2.setColor(Cores.TEXTO);
            g2.drawString("FASE "+fase, x + MARGEM, yTexto );

            String textoPontos = "PONTOS " + pontos;
            g2.setColor(Cores.PONTUACAO);
            g2.drawString(textoPontos, x + largura - MARGEM - fm.stringWidth(textoPontos), yTexto);

            // Um coracao por vida maxima, cheio enquanto a vida existir
            int larguraCoracao = EstiloVisual.LARGURA_CORACAO;
            int totalCoracoes = vidasMaximas * larguraCoracao
                    + (vidasMaximas - 1) * ESPACO_CORACOES;
            int xCoracao = x + (largura - totalCoracoes) / 2;
            int yCoracao = y + (altura - EstiloVisual.ALTURA_CORACAO) / 2;

            for (int i = 0; i < vidasMaximas; i++) {
                EstiloVisual.desenharCoracaoPixel(g2,
                        xCoracao + i * (larguraCoracao + ESPACO_CORACOES),
                        yCoracao, i < vidas);
            }


        }finally {
            g2.dispose();
        }
    }






}