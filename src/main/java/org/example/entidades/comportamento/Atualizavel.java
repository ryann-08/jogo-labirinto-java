package org.example.entidades.comportamento;

import org.example.mapa.Mapa;

// Contrato para objetos que precisam agir a cada ciclo do jogo (ex: inimigos)
public interface Atualizavel {
    // Método executado no loop do jogo; recebe o mapa para checar paredes ou a posição do jogador
    void atualizar (Mapa mapa);


}


