
package org.example.entidades;

import org.example.entidades.comportamento.Coletavel;
import org.example.visual.Cores;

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

    // O projeto utiliza uma grade de 20 colunas por 15 linhas, com células de 32 px.
    private static final int TAMANHO_CELULA = 32;

    /**
     * Cria um ponto na coordenada indicada.
     * A validação de coordenadas negativas é herdada do construtor de Coisa.
     */
    public Ponto(int linha, int coluna) {
        super(linha, coluna);
    }

    /**
     * Desenha o ponto no centro da célula que ocupa.
     * O Graphics2D é copiado para que cor e configurações deste desenho
     * não alterem o contexto gráfico usado pelos outros elementos.
     */
    @Override
    public void desenhar(Graphics2D g) {
        Objects.requireNonNull(g, "O contexto gráfico não pode ser null.");

        // Converte coordenadas da grade (linha/coluna) para pixels da janela.
        int origemX = getColuna() * TAMANHO_CELULA;
        int origemY = getLinha() * TAMANHO_CELULA;

        // Define um círculo pequeno centralizado dentro da célula.
        int diametro = 10;
        int x = origemX + (TAMANHO_CELULA - diametro) / 2;
        int y = origemY + (TAMANHO_CELULA - diametro) / 2;

        Graphics2D g2 = (Graphics2D) g.create();

        try {
            // Suaviza a borda do círculo.
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Utiliza a cor centralizada no Cores.java.
            g2.setColor(Cores.PONTO);
            g2.fillOval(x, y, diametro, diametro);

            // Adiciona um contorno para melhorar o contraste.
            g2.setColor(Cores.PONTO.darker());
            g2.drawOval(x, y, diametro, diametro);

        } finally {
            // Libera a cópia do contexto gráfico.
            g2.dispose();
        }
    }
}
