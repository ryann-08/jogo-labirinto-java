
package org.example;

// Responsável por representar o jogador dentro do labirinto,
// controlando sua posição, direção, movimentação e estados
// durante a execução do jogo.
public class Jogador {

    // Coordenadas que representam a posição atual no mapa.
    private int linha;
    private int coluna;

    // Armazena a posição de origem de cada deslize,
    // permitindo o retorno do jogador após perder uma vida.
    private int linhaInicioDeslize;
    private int colunaInicioDeslize;

    // Direção atual da movimentação do jogador.
    private Direcao direcao = Direcao.NENHUMA;

    // Estados que representam as condições atuais do jogador.
    private boolean deslizando = false;
    private boolean chegouNaSaida = false;
    private boolean morreu = false;

    // Inicializa o jogador na posição determinada
    // pelas coordenadas recebidas.
    public Jogador(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;

        // Inicializa as coordenadas de origem do deslize.
        this.linhaInicioDeslize = linha;
        this.colunaInicioDeslize = coluna;
    }

    // Define a direção e inicia o movimento do jogador,
    // desde que ele esteja parado, vivo e não tenha
    // concluído a fase.
    public void definirDirecao(Direcao direcao) {

        // Impede mudanças de direção durante o deslize
        // e evita comandos inválidos de movimentação.
        if (!deslizando && !morreu && !chegouNaSaida
                && direcao != null && direcao != Direcao.NENHUMA) {

            // Guarda a posição atual antes de iniciar
            // um novo deslize.
            linhaInicioDeslize = linha;
            colunaInicioDeslize = coluna;

            this.direcao = direcao;
            this.deslizando = true;
        }
    }

    // Realiza o deslize automático pelo labirinto.
    // A cada atualização do jogo, avança uma posição
    // até encontrar uma barreira ou ter o movimento interrompido.
    public void mover(Mapa mapa) {

        // Encerra o método caso o jogador esteja parado.
        if (!deslizando) {
            return;
        }

        // Calcula a próxima posição sem alterar
        // imediatamente as coordenadas atuais.
        int proximaLinha = linha;
        int proximaColuna = coluna;

        // Determina qual coordenada será modificada
        // de acordo com a direção atual do movimento.
        switch (direcao) {

            case CIMA:
                proximaLinha--;
                break;

            case BAIXO:
                proximaLinha++;
                break;

            case ESQUERDA:
                proximaColuna--;
                break;

            case DIREITA:
                proximaColuna++;
                break;

            default:
                parar();
                return;
        }

        // Consulta o mapa antes de confirmar o movimento.
        // Caso exista uma parede, interrompe o deslize.
        if (mapa.ehParede(proximaLinha, proximaColuna)) {
            parar();
        } else {

            // Atualiza a posição somente se não houver parede.
            linha = proximaLinha;
            coluna = proximaColuna;
        }
    }

    // Interrompe o movimento e redefine a direção
    // para o estado inicial.
    public void parar() {
        deslizando = false;
        direcao = Direcao.NENHUMA;
    }

    // Registra a chegada à saída e interrompe o movimento.
    // Deve ser chamado após a validação das condições
    // necessárias para concluir a fase.
    public void marcarChegadaNaSaida() {
        if (!morreu) {
            chegouNaSaida = true;
            parar();
        }
    }

    // Registra a morte do jogador e interrompe
    // sua movimentação.
    public void morrer() {
        if (!chegouNaSaida) {
            morreu = true;
            parar();
        }
    }

    // Reposiciona o jogador e redefine seus estados
    // ao reiniciar ou iniciar uma nova fase.
    public void reiniciar(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;

        // Atualiza as coordenadas de origem do deslize.
        this.linhaInicioDeslize = linha;
        this.colunaInicioDeslize = coluna;

        morreu = false;
        chegouNaSaida = false;

        parar();
    }

    // Retorna o jogador à posição de onde iniciou
    // o último deslize após perder uma vida.
    // Deve ser chamado pelo jogo caso ainda existam vidas.
    public void voltarAoInicioDeslize() {
        if (morreu) {
            reiniciar(linhaInicioDeslize, colunaInicioDeslize);
        }
    }

    // Métodos de consulta utilizados pelas demais classes
    // para acessar a posição, direção e estados do jogador.
    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    public Direcao getDirecao() {
        return direcao;
    }

    public boolean estaDeslizando() {
        return deslizando;
    }

    public boolean chegouNaSaida() {
        return chegouNaSaida;
    }

    public boolean morreu() {
        return morreu;
    }
}
