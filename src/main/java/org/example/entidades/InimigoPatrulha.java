
package org.example.entidades;

import java.awt.Color;
import java.awt.Graphics2D;

import org.example.mapa.Mapa;
import org.example.visual.Cores;

public class InimigoPatrulha extends Inimigo {

    private int direcao = 1;

    public InimigoPatrulha(int linha, int coluna) {
        super(linha, coluna);
    }

    @Override
    public void mover(Mapa mapa) {

        // Obtém a posição atual do inimigo
        int linhaAtual = getLinha();
        int colunaAtual = getColuna();

        // Calcula a próxima posição
        int novaLinha = linhaAtual;
        int novaColuna = colunaAtual + direcao;

        // Verifica os limites do mapa e as paredes
        if (novaLinha < 0 || novaLinha >= mapa.getLinhas()
                || novaColuna < 0 || novaColuna >= mapa.getColunas()
                || mapa.ehParede(novaLinha, novaColuna)) {

            // Inverte a direção
            direcao *= -1;
            return;
        }

        // Atualiza a posição
        definirPosicao(novaLinha, novaColuna);
    }

    @Override
    public void desenhar(Graphics2D g) {

        int tamanho = 32;

        int x = getColuna() * tamanho;
        int y = getLinha() * tamanho;

        // Corpo do inimigo
        g.setColor(Cores.INIMIGO);
        g.fillOval(
                x + 4,
                y + 4,
                tamanho - 8,
                tamanho - 8
        );

        // Olhos
        g.setColor(Color.WHITE);

        g.fillOval(x + 9, y + 10, 5, 5);
        g.fillOval(x + 19, y + 10, 5, 5);
    }
}
