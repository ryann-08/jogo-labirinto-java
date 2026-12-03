
package org.example.entidades;

import org.example.visual.Cores;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Objects;

/**
 * Representa a saída da fase.
 *
 * Esta classe é responsável apenas pela representação visual
 * do portal de saída. A verificação da vitória e o avanço
 * para a próxima fase ficam sob responsabilidade da TelaJogo.
 */
public class Saida extends Coisa {

    // Dimensão de cada célula da grade, em pixels.
    private static final int TAMANHO_CELULA = 32;

    // Cor escura do interior do portal e da porta.
    private static final Color COR_INTERIOR =
            new Color(18, 48, 43);

    private static final Color COR_PORTA =
            new Color(25, 83, 68);

    /**
     * Cria a saída na coordenada informada.
     */
    public Saida(int linha, int coluna) {
        super(linha, coluna);
    }

    /**
     * Desenha um portal futurista com uma porta no centro.
     */
    @Override
    public void desenhar(Graphics2D g) {
        Objects.requireNonNull(
                g,
                "O contexto gráfico não pode ser null."
        );

        // Converte coordenadas da grade para pixels.
        int origemX = getColuna() * TAMANHO_CELULA;
        int origemY = getLinha() * TAMANHO_CELULA;

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            // Suaviza as bordas dos elementos.
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // 1. Fundo escuro do portal.
            g2.setColor(COR_INTERIOR);
            g2.fillRoundRect(
                    origemX + 4,
                    origemY + 3,
                    TAMANHO_CELULA - 8,
                    TAMANHO_CELULA - 6,
                    12,
                    12
            );

            // 2. Moldura externa verde neon.
            g2.setColor(Cores.SAIDA);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRoundRect(
                    origemX + 4,
                    origemY + 3,
                    TAMANHO_CELULA - 8,
                    TAMANHO_CELULA - 6,
                    12,
                    12
            );

            // 3. Desenha a estrutura da porta.
            g2.setColor(COR_PORTA);
            g2.fillRoundRect(
                    origemX + 10,
                    origemY + 6,
                    13,
                    21,
                    3,
                    3
            );

            // 4. Contorno luminoso da porta.
            g2.setColor(Cores.SAIDA);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(
                    origemX + 10,
                    origemY + 6,
                    13,
                    21,
                    3,
                    3
            );

            // 5. Detalhe interno da porta.
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(
                    origemX + 13,
                    origemY + 10,
                    origemX + 20,
                    origemY + 10
            );

            // 6. Maçaneta luminosa.
            g2.setColor(Color.WHITE);
            g2.fillOval(
                    origemX + 19,
                    origemY + 16,
                    2,
                    2
            );

        } finally {
            // Libera a cópia do contexto gráfico.
            g2.dispose();
        }
    }
}
