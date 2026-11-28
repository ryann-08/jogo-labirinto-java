
package org.example;


// Define as possíveis direções de movimentação do jogador.
// Utilizada pelas classes Teclado e Jogador para padronizar
// os comandos de movimento dentro do labirinto.

public enum Direcao {

    CIMA,
    BAIXO,
    ESQUERDA,
    DIREITA,

// Representa a ausência de uma direção ativa.
    NENHUMA
}
