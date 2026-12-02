
package org.example.jogo;
import org.example.entidades.comportamento.Perigoso;

import java.util.Arrays;

// Gerencia vidas, pontos, histórico e desbloqueio das fases.
public class GerenciadorPartida {

    public static final int TOTAL_FASES = 5;
    public static final int VIDAS_INICIAIS = 3;

    private int vidas;
    private int pontos;

    private int[] historicoPontos;
    private int indiceHistorico;

    // Índice 0 representa a fase 1.
    // Essa variável deve existir somente uma vez.
    private int faseMaximaDesbloqueada = 0;

    public GerenciadorPartida() {
        this.vidas = VIDAS_INICIAIS;
        this.pontos = 0;
        this.historicoPontos = new int[TOTAL_FASES];
        this.indiceHistorico = 0;
    }

    public void receberDano(Perigoso perigo) {

        if (perigo == null) {
            return;
        }

        if (vidas > 0) {
            vidas = Math.max(0, vidas - perigo.getDano());
        }
    }

    public void coletarItem(String tipoItem) {

        if (tipoItem == null || vidas <= 0) {
            return;
        }

        if (tipoItem.equals("bolinha_pequena")) {

            adicionarPontos(10);

        } else if (tipoItem.equals("bolinha_especial")) {

            adicionarPontos(50);
        }
    }

    public void adicionarPontos(int quantidade) {
        if (vidas <= 0 || quantidade <= 0) {
            return;
        }

        pontos += quantidade;
    }

       // Restaura vidas e devolve a pontuação ao valor do início da fase
           public void reiniciarFase(int pontosNoInicioDaFase) {
          this.vidas = VIDAS_INICIAIS;
       this.pontos = Math.max(0, pontosNoInicioDaFase);
      }

    public void reiniciarVidas() {
        this.vidas = VIDAS_INICIAIS;
    }

    public void registrarFimDePartida() {
        registrarFimDeFase();
    }

    public void registrarFimDeFase() {
        if (indiceHistorico < historicoPontos.length) {
            historicoPontos[indiceHistorico] = pontos;
            indiceHistorico++;
        }
    }

    // Recebe o número da fase concluída.
    public void concluirFaseAtual(int numeroFase) {

        if (numeroFase < 1 || numeroFase > TOTAL_FASES) {
            return;
        }

        registrarFimDeFase();

        // Desbloqueia somente a próxima fase da progressão.
        if (numeroFase - 1 == faseMaximaDesbloqueada
                && faseMaximaDesbloqueada < TOTAL_FASES - 1) {

            faseMaximaDesbloqueada++;

            System.out.println(
                    "Parabéns! Fase " + numeroFase
                            + " concluída. Próxima fase desbloqueada!"
            );
        }

        if (numeroFase == TOTAL_FASES) {
            System.out.println(
                    "Parabéns! Você zerou todas as fases do jogo!"
            );
        }
    }

    public boolean isFaseLiberada(int numeroFase) {
        return numeroFase >= 1
                && numeroFase <= TOTAL_FASES
                && (numeroFase - 1) <= faseMaximaDesbloqueada;
    }

    public int getVidas() {
        return vidas;
    }

    public int getPontos() {
        return pontos;
    }

    public int[] getHistoricoPontos() {
        return historicoPontos.clone();
    }

    // Reinicia vidas e pontos, preservando as fases desbloqueadas.
    public void reiniciar() {
        reiniciarVidas();
        this.pontos = 0;
        this.indiceHistorico = 0;
        Arrays.fill(historicoPontos, 0);
    }

}
