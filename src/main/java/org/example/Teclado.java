
package org.example;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


//  Responsável por capturar os comandos do teclado
//  e convertê-los em direções de movimentação do jogador.
public class Teclado implements KeyListener {

//  Armazena a direção identificada pelo teclado.
//  Inicialmente, nenhum comando está ativo.
    private Direcao direcao = Direcao.NENHUMA;


//  Retorna a direção atual para que outras classes
//  possam consultar o comando realizado pelo usuário.
    public Direcao getDirecao() {
        return direcao;
    }


//  Identifica a tecla pressionada e atualiza a direção
//  de acordo com as setas direcionais do teclado.
    @Override
    public void keyPressed(KeyEvent e) {

//   Obtém o código da tecla pressionada.
        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
                direcao = Direcao.CIMA;
                break;

            case KeyEvent.VK_DOWN:
                direcao = Direcao.BAIXO;
                break;

            case KeyEvent.VK_LEFT:
                direcao = Direcao.ESQUERDA;
                break;

            case KeyEvent.VK_RIGHT:
                direcao = Direcao.DIREITA;
                break;
        }
    }


//  Redefine a direção quando a tecla correspondente
//  ao comando ativo é solta.
    @Override
    public void keyReleased(KeyEvent e) {

//   Evita que a soltura de outra tecla
//   interrompa o comando de direção atual.
        switch (e.getKeyCode()) {

            case KeyEvent.VK_UP:
                if (direcao == Direcao.CIMA) {
                    direcao = Direcao.NENHUMA;
                }
                break;

            case KeyEvent.VK_DOWN:
                if (direcao == Direcao.BAIXO) {
                    direcao = Direcao.NENHUMA;
                }
                break;

            case KeyEvent.VK_LEFT:
                if (direcao == Direcao.ESQUERDA) {
                    direcao = Direcao.NENHUMA;
                }
                break;

            case KeyEvent.VK_RIGHT:
                if (direcao == Direcao.DIREITA) {
                    direcao = Direcao.NENHUMA;
                }
                break;
        }
    }


//  Método exigido pela interface KeyListener.
//  Não utilizado, pois o jogo trabalha com eventos
//  de pressionamento e soltura das teclas direcionais.
    @Override
    public void keyTyped(KeyEvent e) {
    }
}
