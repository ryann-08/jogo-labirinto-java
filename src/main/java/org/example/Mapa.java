
package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Mapa {

    // Atributos final: garantem que a estrutura do mapa não seja substituída após criada

    private final boolean[][] paredes;      // Matriz onde true = parede e false = chão livre
    private final List<Coisa> coisas;       // Lista com todos os objetos ativos na fase

    private final int linhas;               // Altura total do grid
    private final int colunas;              // Largura total do grid

    private final Posicao posicaoInicial;   // Coordenada onde o jogador começa a fase


    // Construtor

    public Mapa(
            boolean[][] paredes,
            List<Coisa> coisas,
            Posicao posicaoInicial
    ) {

        // interrompe a execução se parâmetros obrigatórios vierem nulos
        Objects.requireNonNull(
                paredes,
                "A matriz de paredes não pode ser null."
        );

        Objects.requireNonNull(
                posicaoInicial,
                "A posição inicial não pode ser null."
        );

        // Garante que a matriz possui pelo menos 1 linha e 1 coluna válidas
        if (paredes.length == 0 || paredes[0] == null
                || paredes[0].length == 0) {

            throw new IllegalArgumentException(
                    "O mapa precisa possuir linhas e colunas."
            );
        }

        this.linhas = paredes.length;       // Quantidade de linhas da matriz
        this.colunas = paredes[0].length;   // Quantidade de colunas baseada na primeira linha

        // cria uma nova matriz interna para que alterações externas
        // na variável original não corrompam o estado interno do Mapa

        this.paredes = new boolean[linhas][colunas];

        for (int i = 0; i < linhas; i++) {

            // Verifica se nenhuma linha é nula ou tem largura diferente das demais

            if (paredes[i] == null
                    || paredes[i].length != colunas) {

                throw new IllegalArgumentException(
                        "Todas as linhas precisam ter o mesmo tamanho."
                );
            }
            // Copia os valores booleanos da linha 'i' original para a matriz interna de forma otimizada
            System.arraycopy(
                    paredes[i],
                    0,
                    this.paredes[i],
                    0,
                    colunas
            );
        }

        // se 'coisas' for null, cria lista vazia; senão, cria uma cópia mutável da lista

        this.coisas = coisas == null
                ? new ArrayList<>()
                : new ArrayList<>(coisas);

        // Impede que existam referências nulas escondidas dentro da lista de objetos
        if (this.coisas.contains(null)) {
            throw new IllegalArgumentException(
                    "A lista não pode conter objetos null."
            );
        }

        // Valida se o jogador não nasce fora do grid nem dentro de uma parede

        validarPosicao(
                posicaoInicial.linha(),
                posicaoInicial.coluna()
        );

        if (ehParede(
                posicaoInicial.linha(),
                posicaoInicial.coluna()
        )) {

            throw new IllegalArgumentException(
                    "A posição inicial não pode ser uma parede."
            );
        }

        this.posicaoInicial = posicaoInicial;

        // Percorre todos os objetos da fase validando se estão dentro do mapa e fora de paredes

        for (Coisa coisa : this.coisas) {

            validarPosicao(
                    coisa.getLinha(),
                    coisa.getColuna()
            );

            if (ehParede(
                    coisa.getLinha(),
                    coisa.getColuna()
            )) {

                throw new IllegalArgumentException(
                        "Não é permitido posicionar objetos em paredes."
                );
            }
        }
    }


    // Validação interna para métodos que exigem coordenadas estritamente dentro dos índices da matriz

    private void validarPosicao(int linha, int coluna) {

        if (linha < 0 || linha >= linhas
                || coluna < 0 || coluna >= colunas) {

            throw new IllegalArgumentException(
                    "Posição fora dos limites do mapa."
            );
        }
    }


    // Verifica colisão: retorna true se houver parede OU se a coordenada sair das bordas do mapa
    // (tratar fora do mapa como parede impede o jogador de escapar da tela)

    public boolean ehParede(int linha, int coluna) {

        if (linha < 0 || linha >= linhas
                || coluna < 0 || coluna >= colunas) {

            return true;
        }

        return paredes[linha][coluna];
    }


    // Retorna uma lista imutável com todos os objetos localizados exatamente naquela célula

    public List <Coisa> oQueTem(int linha, int coluna) {
        List <Coisa> encontrados = new ArrayList<>();
        for (Coisa coisa : coisas) {

            if (coisa.getLinha() == linha
                    && coisa.getColuna() == coluna) {

               encontrados.add(coisa);
            }
        }

        return List.copyOf(encontrados);
    }


    // Conta quantos itens coletáveis ainda restam no mapa (usado para saber se o jogador venceu/liberou saída)

    public int pontosRestantes() {

        int quantidade = 0;

        for (Coisa coisa : coisas) {

            if (coisa instanceof Coletavel) {   // Checa se o objeto implementa a interface de marcação Coletavel
                quantidade++;
            }
        }

        return quantidade;
    }


    // Retorna a posição inicial do jogador

    public Posicao posicaoInicial() {
        return posicaoInicial;
    }


    // Retorna cópia não modificável para que a tela (Painel) desenhe os itens sem risco de alterá-los

    public List<Coisa> getCoisas() {
        return List.copyOf(coisas);
    }


    // Único método autorizado a remover um objeto da fase (ex: ao coletar um ponto)

    public boolean remover(Coisa coisa) {

        Objects.requireNonNull(
                coisa,
                "O objeto não pode ser null."
        );

        return coisas.remove(coisa);
    }


    // Retorna a quantidade de linhas

    public int getLinhas() {
        return linhas;
    }


    // Retorna a quantidade de colunas

    public int getColunas() {
        return colunas;
    }
}

