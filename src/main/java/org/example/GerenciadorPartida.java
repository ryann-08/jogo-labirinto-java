package org.example;

// GerenciadorPartida - O "Backend" do Jogo (Regras de Negócio e Dados)
// Responsável por gerenciar as vidas do jogador, a pontuação atual
// e a estrutura de vetor (array) para salvar o histórico de partidas.

public class GerenciadorPartida {

    // Variáveis de estado do jogo
    private int vidas;
    private int pontos;

    // A Estrutura de Vetor/Array (Histórico das últimas 5 fases e suas pontuações)
    private int[] historicoPontos;
    private int indiceHistorico; // Controla em qual posição do vetor vamos salvar a próxima pontuação

    // Variavel para controlar qual é a fase atual maxima liberada (comeca na fase 1 indice 0)
    private int faseMaximaDesbloqueada = 0;

    // Construtor
    public GerenciadorPartida() {
        // Inicializa o jogo com 3 vidas e 0 pontos
        this.vidas = 3;
        this.pontos = 0;

        // Instancia o vetor de histórico com tamanho fixo de 5 posições
        this.historicoPontos = new int[5];
        this.indiceHistorico = 0;
    }

    // Método quando o boneco encosta no espinho (tira 1 vida)
    public void colidirComEspinho() {
        if (vidas > 0) {
            vidas--;
        }
    }

    // Método mantido para compatibilidade com a TelaJogo (retira 1 vida diretamente)
    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    // Metodo quando colide com o fantasminha e tira (2 vidas)
    public void colidirFantasma() {
        if (vidas > 0) {
            vidas -= 2;
        }
    }

    // Metodo para adicionar pontos com base no item coletado
    public void coletarItem(String tipoItem) {
        if (tipoItem.equals("bolinha_pequena")) {
            adicionarPontos(10); // aqui adiciona 10 pontos
        } else if (tipoItem.equals("bolinha_especial")) {
            adicionarPontos(50); // adiciona 50 pontos caso pegue a bolinha especial
        }
    }

    // Metodo chamado quando o jogador pontua no jogo
    public void adicionarPontos(int quantidade) {
        pontos += quantidade;
    }

    // Salva a pontuação atual no vetor de histórico quando a partida acaba
    public void registrarFimDePartida() {
        if (indiceHistorico < historicoPontos.length) {
            historicoPontos[indiceHistorico] = pontos;
            indiceHistorico++;
        }
    }

    // Esse metodo registra e guarda a pontuacao final da fase atual no vetor de historico
    public void registrarFimDeFase() {
        if (indiceHistorico < historicoPontos.length) {
            historicoPontos[indiceHistorico] = pontos;
            indiceHistorico++;
        }
    }

    // Metodo chamado quando o jogador vence uma fase
    public void concluirFaseAtual(int pontuacaoFase) {
        registrarFimDeFase();

        if (faseMaximaDesbloqueada < 4) {
            faseMaximaDesbloqueada++;
            System.out.println("Parabéns! Fase concluída. Próxima fase desbloqueada!");
        } else {
            System.out.println("Parabéns! Você zerou todas as fases do jogo!");
        }
    }

    // Metodo para a tela de seleção de fases consultar se o jogador pode entrar na fase
    public boolean isFaseLiberada(int numeroFase) {
        return (numeroFase - 1) <= faseMaximaDesbloqueada;
    }

    // Métodos Getters para consultar os dados na tela
    public int getVidas() {
        return vidas;
    }

    public int getPontos() {
        return pontos;
    }

    // Retorna o vetor de histórico
    public int[] getHistoricoPontos() {
        return historicoPontos;
    }

    // Reseta os dados para reiniciar a partida
    public void reiniciar() {
        this.vidas = 3;
        this.pontos = 0;
        this.indiceHistorico = 0;
    }
}