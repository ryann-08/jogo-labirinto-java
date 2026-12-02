package org.example.entidades;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Objects;

/**
 * Representa a saída da fase.
 *
 * Esta classe não decide se o jogador já coletou todos os pontos nem avança
 * para a próxima fase. Ela apenas representa e desenha a saída.
 * A verificação das condições de vitória deve ficar na lógica da partida.
 */
public class Saida extends Coisa {

    // Dimensão de cada célula da grade, em pixels.
    private static final int TAMANHO_CELULA = 32;

    // Tons de verde usados para representar o portal de saída.
    private static final Color COR_SAIDA = new Color(168, 240, 106);
    private static final Color COR_INTERIOR = new Color(35, 75, 55);

    /**
     * Cria a saída na coordenada informada.
     * A validação básica das coordenadas é herdada de Coisa.
     */
    public Saida(int linha, int coluna) {
        super(linha, coluna);
    }

    /**
     * Desenha uma moldura de saída com um portal no centro da célula.
     */
    @Override
    public void desenhar(Graphics2D g) {
        Objects.requireNonNull(g, "O contexto gráfico não pode ser null.");

        // Transforma as coordenadas da grade em posição de desenho na tela.
        int origemX = getColuna() * TAMANHO_CELULA;
        int origemY = getLinha() * TAMANHO_CELULA;

        Graphics2D g2 = (Graphics2D) g.create();
        try {
            // Suaviza as bordas arredondadas do portal.
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Desenha a área escura interna da saída.
            g2.setColor(COR_INTERIOR);
            g2.fillRoundRect(
                    origemX + 5,
                    origemY + 3,
                    TAMANHO_CELULA - 10,
                    TAMANHO_CELULA - 6,
                    10,
                    10
            );

            // Desenha a moldura verde ao redor da saída.
            g2.setColor(COR_SAIDA);
            g2.setStroke(new BasicStroke(3f));
            g2.drawRoundRect(
                    origemX + 5,
                    origemY + 3,
                    TAMANHO_CELULA - 10,
                    TAMANHO_CELULA - 6,
                    10,
                    10
            );

            // Desenha o portal oval no centro.
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(
                    origemX + 11,
                    origemY + 7,
                    TAMANHO_CELULA - 22,
                    TAMANHO_CELULA - 14
            );
        } finally {
            // Descarta a cópia do contexto gráfico.
            g2.dispose();
        }
    }
}
