
package org.example.entidades;

import org.example.entidades.comportamento.Atualizavel;
import org.example.mapa.Mapa;
import org.example.entidades.comportamento.Perigoso;

public abstract class Inimigo extends Coisa
        implements Perigoso, Atualizavel {

    protected int dano = 1;

    // Controla a frequência de movimentação dos inimigos.
    private static final int TICKS_ENTRE_MOVIMENTOS = 8;

    private int contadorTicks = 0;

    public Inimigo(int linha, int coluna) {
        super(linha, coluna);
    }

    @Override
    public int getDano() {
        return dano;
    }

    public abstract void mover(Mapa mapa);

    @Override
    public void atualizar(Mapa mapa) {

        contadorTicks++;

        if (contadorTicks >= TICKS_ENTRE_MOVIMENTOS) {

            contadorTicks = 0;

            mover(mapa);
        }
    }
}
