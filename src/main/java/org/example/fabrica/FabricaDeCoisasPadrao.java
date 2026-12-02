package org.example.fabrica;

import org.example.entidades.*;

/**
 * Implementação concreta da fábrica responsável por transformar os símbolos
 * presentes nos arquivos TXT em objetos do jogo.
 *
 * Esta classe implementa a interface FabricaDeCoisas que já existe no projeto.
 * Não é necessário alterar a interface nem o CarregadorDeFase.
 *
 * Símbolos reconhecidos pelo carregador:
 * '.' = Ponto coletável;
 * '^' = Espinho;
 * 'S' = Saída;
 * 'I' = Inimigo patrulheiro.
 *
 * Os símbolos '#', ' ', e 'J' não são tratados aqui:
 * - '#' representa uma parede e é armazenado na matriz de paredes do Mapa;
 * - ' ' representa chão vazio;
 * - 'J' representa a posição inicial do jogador e é tratado pelo CarregadorDeFase.
 */
public class FabricaDeCoisasPadrao implements FabricaDeCoisas {

    /**
     * Cria a classe concreta correspondente ao símbolo informado.
     *
     * @param simbolo caractere encontrado no arquivo TXT da fase
     * @param linha linha da grade onde o objeto deve nascer
     * @param coluna coluna da grade onde o objeto deve nascer
     * @return objeto concreto correspondente ao símbolo
     * @throws IllegalArgumentException quando o símbolo não representa um objeto
     */
    @Override
    public Coisa criar(char simbolo, int linha, int coluna) {

        // A expressão switch garante que cada símbolo tenha um único destino.
        // Os construtores das classes concretas recebem as coordenadas originais.
        return switch (simbolo) {
            case '.' -> new Ponto(linha, coluna);
            case '^' -> new Espinho(linha, coluna);
            case 'S' -> new Saida(linha, coluna);
            case 'I' -> new InimigoPatrulha(linha, coluna);

            // Símbolos como '#', ' ', e 'J' são tratados pelo CarregadorDeFase.
            // Qualquer outro caractere indica erro no arquivo ou na chamada da fábrica.
            default -> throw new IllegalArgumentException(
                    "Símbolo não reconhecido pela fábrica: '" + simbolo + "'."
            );
        };
    }
}
