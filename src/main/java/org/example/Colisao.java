
package org.example;

// Responsável por identificar os objetos encontrados
// pelo jogador durante sua movimentação pelo labirinto.
public class Colisao {

    // Armazena o objeto encontrado na posição atual
    // do jogador. Caso não exista um objeto, será null.
    private Coisa oQueEncontrou;

    // Verifica o objeto presente na posição atual do jogador,
    // utilizando suas coordenadas para consultar o mapa.
    // Deve ser chamado a cada avanço durante o deslize.
    public void verificarCaminho(Jogador jogador, Mapa mapa) {

        // Obtém as coordenadas atuais do jogador.
        int linha = jogador.getLinha();
        int coluna = jogador.getColuna();

        // Consulta o mapa e armazena o objeto encontrado,
        // que poderá ser um ponto, espinho, saída ou inimigo.
        oQueEncontrou = mapa.oQueTem(linha, coluna);
    }

    // Retorna o resultado da última verificação para que
    // a classe Jogo execute a ação correspondente ao objeto.
    public Coisa oQueEncontrou() {
        return oQueEncontrou;
    }
}
