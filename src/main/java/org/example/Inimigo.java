package org.example;

public abstract class Inimigo extends Coisa
        implements Perigoso, Atualizavel {

    protected int dano = 1;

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
        mover(mapa);
    }
}