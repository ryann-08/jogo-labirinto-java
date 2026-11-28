package org.example;

// GerenciadorPartida - O "Backend" do Jogo (Regras de Negócio e Dados)
// Responsável por gerenciar as vidas do jogador, a pontuação atual
// e a estrutura de vetor (array) para salvar o histórico de partidas.

public class GerenciadorPartida {

    //  Variáveis de estado do jogo
    private int vidas;
    private int pontos;

    //  A Estrutura de Vetor/Array  (Histórico das últimas 5 fases e suas pontuações)
    private int[] historicoPontos;
    private int indiceHistorico; // Controla em qual posição do vetor vamos salvar a próxima pontuação

    //Variavel para controlar qual é a fase atual maxima liberada (comeca na fase 1 indice 0)
    private int faseMaximaDesbloqueada = 0;


    //---- metodo
    public GerenciadorPartida() {
        // Inicializa o jogo com 3 vidas e 0 pontos
        this.vidas = 3;
        this.pontos = 0;

        //  Instancia o vetor de histórico com tamanho fixo de 5 posições
        this.historicoPontos = new int[5];
        this.indiceHistorico = 0;
    }

    //  Metodo quando o boneco encosta no espinho (tira 1 vida)
    public void colidirComEspinho() {
        if (vidas > 0) {
            vidas--;
        }
    }
    //Metodo quando colidico o fantasminha e tira (2 vidas)
    public void colidirFantasma(){
        if (vidas > 0){
            vidas -= 2;
        }
    }

    //Metodo para adicionar pontos com base no item coletado
    public void coletarItem(String tipoItem){
        if (tipoItem.equals("bolinha_pequena")){
            adicionarPontos(10);//aqui adiciona 10 pontos
        } else if (tipoItem.equals("bolinha_especial")) {
            adicionarPontos(50); //adiciona 50 pontos caso peque a bolinha especial

        }
    }

    //  Metodo chamado quando o jogador pontua no jogo
    public void adicionarPontos(int quantidade) {
        pontos += quantidade;
    }

    //  Salva a pontuação atual no vetor de histórico quando a partida acaba
    public void registrarFimDePartida() {
        // Se o vetor ainda tiver espaço, guarda a pontuação
        if (indiceHistorico < historicoPontos.length) {
            historicoPontos[indiceHistorico] = pontos;
            indiceHistorico++;
        }
    }

    //esse metodo registra e guarda a pontuacao final da fase atual no vetor de historico
    public void registrarFimDeFase(){
        //o if garante que so vai tentar salvar a pontuacao se o indice historico
        //estiver dentro do limite ou seja menor que 5
        if (indiceHistorico < historicoPontos.length){
            historicoPontos[indiceHistorico] = pontos;
            indiceHistorico++;
        }
    }

    // Metodo chamado quando o jogador vence uma fase
    public void concluirFaseAtual(int pontuacaoFase) {
        // Registra a pontuação no histórico (usando o metodo que já fizemos)
        registrarFimDeFase();

        // Libera a próxima fase, se ainda houver (máximo 5 fases, índices de 0 a 4)
        if (faseMaximaDesbloqueada < 4) {
            faseMaximaDesbloqueada++;
            System.out.println("Parabéns! Fase concluída. Próxima fase desbloqueada!");
        } else {
            System.out.println("Parabéns! Você zerou todas as fases do jogo!");
        }
    }

    // Metodo para a tela de seleção de fases consultar se o jogador pode entrar na fase
    public boolean isFaseLiberada(int numeroFase) {
        // Ex: numeroFase de 1 a 5. Convertemos para índice (0 a 4)
        return (numeroFase - 1) <= faseMaximaDesbloqueada;
    }

    //  Métodos Getters para consultar os dados na tela (para desenhar na interface gráfica)
    public int getVidas() {
        return vidas;
    }

    public int getPontos() {
        return pontos;
    }

    //  Retorna o vetor de histórico
    //aqui é caso o usuario vamos supor que passou ate a terceira fase
    //ele quer ver a quantidade de pontos que ele pegou, esse metodo consegue acessar o vetor e retornar o valor
    public int[] getHistoricoPontos() {
        return historicoPontos;
    }

    //  Reseta os dados para reiniciar a partida
    public void reiniciar() {
        this.vidas = 3;
        this.pontos = 0;
    }
}