package org.example.entidades;

import org.example.entidades.comportamento.Perigoso;
import org.example.visual.Cores;
import java.awt.BasicStroke;

import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.util.Objects;

/**
 * Representa um obstáculo perigoso que permanece parado no mapa.
 *
 * A regra de perder vida ao tocar no espinho não fica nesta classe.
 * Esta classe representa o objeto e é responsável apenas por desenhá-lo.
 * A lógica de colisão deve ser executada pela classe que controla a partida.
 */
public class Espinho extends Coisa implements Perigoso {


    private static final int DANO = 1;

    @Override
    public int getDano() {
        return DANO;
    }

    // Dimensão de cada célula da grade, em pixels.
    private static final int TAMANHO_CELULA = 32;

    /**
     * Cria um espinho na posição recebida.
     * A classe Coisa valida se as coordenadas não são negativas.
     */
    public Espinho(int linha, int coluna) {
        super(linha, coluna);
    }

    /**
     * Desenha um espinho triangular centralizado na célula.
     * O formato é visual; a colisão é responsabilidade de outra parte do jogo.
     */
    @Override
    public void desenhar(Graphics2D g) {
        Objects.requireNonNull(g, "O contexto gráfico não pode ser null.");

        // Calcula o canto superior esquerdo da célula em pixels.
        int origemX = getColuna() * TAMANHO_CELULA;
        int origemY = getLinha() * TAMANHO_CELULA;

        // Define os três vértices do triângulo dentro da célula.
        int[] pontosX = {
                origemX + TAMANHO_CELULA / 2,
                origemX + TAMANHO_CELULA - 5,
                origemX + 5
        };
        int[] pontosY = {
                origemY + 4,
                origemY + TAMANHO_CELULA - 5,
                origemY + TAMANHO_CELULA - 5
        };

        // Polygon representa a forma geométrica que será preenchida.
        Polygon triangulo = new Polygon(pontosX, pontosY, 3);

        Graphics2D g2 = (Graphics2D) g.create();
        try {
            // Suaviza as bordas do triângulo.
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Preenche o triângulo com vermelho.
            g2.setColor(Cores.ESPINHO);
            g2.fillPolygon(triangulo);

            // Desenha o contorno vermelho escuro.
            g2.setColor(Cores.ESPINHO_CONTORNO);
            g2.setStroke(new BasicStroke(2f));
            g2.drawPolygon(triangulo);
        } finally {
            // Não deixa alterações gráficas vazarem para o desenho seguinte.
            g2.dispose();
        }
    }
}
