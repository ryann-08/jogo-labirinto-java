
package org.example.entidades;

import org.example.entidades.comportamento.Coletavel;
import org.example.visual.Cores;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Objects;

/**
 * Representa um ponto que o jogador pode coletar para ganhar pontuação.
 *
 * A interface Coletavel funciona como uma marcação: o Mapa consegue contar
 * os objetos coletáveis usando "instanceof Coletavel", sem precisar conhecer
 * a classe concreta Ponto.
 */
public class Ponto extends Coisa implements Coletavel {

    // O projeto utiliza células de 32 pixels.
    private static final int TAMANHO_CELULA = 32;

    /**
     * Cria um ponto na coordenada indicada.
     */
    public Ponto(int linha, int coluna) {
        super(linha, coluna);
    }

    /**
     * Desenha o ponto no centro da célula que ocupa.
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

        // Define o tamanho da moeda.
        int diametro = 12;

        int x = origemX + (TAMANHO_CELULA - diametro) / 2;
        int y = origemY + (TAMANHO_CELULA - diametro) / 2;

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            // Suaviza as bordas do círculo.
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // 1. Preenchimento dourado da moeda.
            g2.setColor(Cores.PONTO);
            g2.fillOval(x, y, diametro, diametro);

            // 2. Pequeno brilho interno.
            g2.setColor(Cores.PONTO_BRILHO);
            g2.fillOval(x + 2, y + 2, 3, 3);

            // 3. Contorno azul-marinho para melhorar o contraste.
            g2.setColor(Cores.PONTO_CONTORNO);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval(x, y, diametro, diametro);

        } finally {
            // Libera a cópia do contexto gráfico.
            g2.dispose();
        }
    }
}
