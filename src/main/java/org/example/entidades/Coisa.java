package org.example.entidades;

import java.awt.Graphics2D; //Biblioteca gráfica do Java usada para desenhar formas e imagens na tela

// Classe abstrata: serve de molde para pontos, inimigos, saída, etc.
public abstract class Coisa {


    // Encapsula a coordenada atual do objeto na grade do labirinto
    private int linha;
    private int coluna;

    // Construtor chamado pelas classes filhas (via super) ao nascerem no mapa
    public Coisa(int linha, int coluna) {
        validarPosicao(linha, coluna);
        this.linha = linha;
        this.coluna = coluna;
    }


    // Getters públicos para qualquer classe consultar onde o objeto está
    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    // "protected": apenas a própria Coisa e suas subclasses (ex: Inimigo) podem mudar sua posição
    protected void definirPosicao(int linha, int coluna) {
        validarPosicao(linha, coluna);
        this.linha = linha;
        this.coluna = coluna;
    }

    // Método privado para evitar repetição da regra de validação
    private void validarPosicao(int linha, int coluna) {
        if (linha < 0 || coluna < 0) {
            throw new IllegalArgumentException(
                    "As coordenadas não podem ser negativas."
            );
        }
    }

    // Método abstrato (sem corpo): obriga cada subclasse a implementar seu próprio desenho na tela
    public abstract void desenhar(Graphics2D g);
}