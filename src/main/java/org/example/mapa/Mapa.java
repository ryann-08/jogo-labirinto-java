
package org.example.mapa;

import org.example.entidades.comportamento.Coletavel;
import org.example.entidades.Coisa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Mapa {

    // Atributos
    private final boolean[][] paredes;
    private final List<Coisa> coisas;
    private final List<Coisa> coisasVisiveis;

    private final int linhas;
    private final int colunas;

    private final Posicao posicaoInicial;

    // Construtor
    public Mapa(
            boolean[][] paredes,
            List<Coisa> coisas,
            Posicao posicaoInicial
    ) {

        Objects.requireNonNull(
                paredes,
                "A matriz de paredes não pode ser null."
        );

        Objects.requireNonNull(
                posicaoInicial,
                "A posição inicial não pode ser null."
        );

        if (paredes.length == 0 || paredes[0] == null
                || paredes[0].length == 0) {

            throw new IllegalArgumentException(
                    "O mapa precisa possuir linhas e colunas."
            );
        }

        this.linhas = paredes.length;
        this.colunas = paredes[0].length;

        // Cria uma cópia interna da matriz
        this.paredes = new boolean[linhas][colunas];

        for (int i = 0; i < linhas; i++) {

            if (paredes[i] == null
                    || paredes[i].length != colunas) {

                throw new IllegalArgumentException(
                        "Todas as linhas precisam ter o mesmo tamanho."
                );
            }

            System.arraycopy(
                    paredes[i],
                    0,
                    this.paredes[i],
                    0,
                    colunas
            );
        }

        // Cria uma lista interna mutável
        this.coisas = coisas == null
                ? new ArrayList<>()
                : new ArrayList<>(coisas);

        // Cria uma visão não modificável da lista original
        this.coisasVisiveis =
                Collections.unmodifiableList(this.coisas);

        // Impede elementos nulos
        if (this.coisas.contains(null)) {
            throw new IllegalArgumentException(
                    "A lista não pode conter objetos null."
            );
        }

        // Valida posição inicial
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

        // Valida posições dos objetos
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

    // Valida coordenadas
    private void validarPosicao(int linha, int coluna) {

        if (linha < 0 || linha >= linhas
                || coluna < 0 || coluna >= colunas) {

            throw new IllegalArgumentException(
                    "Posição fora dos limites do mapa."
            );
        }
    }

    // Verifica se existe parede
    public boolean ehParede(int linha, int coluna) {

        if (linha < 0 || linha >= linhas
                || coluna < 0 || coluna >= colunas) {

            return true;
        }

        return paredes[linha][coluna];
    }

    // Retorna objetos localizados em determinada célula
    public List<Coisa> oQueTem(int linha, int coluna) {

        List<Coisa> encontrados = new ArrayList<>();

        for (Coisa coisa : coisas) {

            if (coisa.getLinha() == linha
                    && coisa.getColuna() == coluna) {

                encontrados.add(coisa);
            }
        }

        return List.copyOf(encontrados);
    }

    // Conta os itens coletáveis restantes
    public int pontosRestantes() {

        int quantidade = 0;

        for (Coisa coisa : coisas) {

            if (coisa instanceof Coletavel) {
                quantidade++;
            }
        }

        return quantidade;
    }

    // Retorna posição inicial
    public Posicao posicaoInicial() {
        return posicaoInicial;
    }

    // Retorna visão não modificável da lista
    public List<Coisa> getCoisas() {
        return coisasVisiveis;
    }

    // Remove um objeto do mapa
    public boolean remover(Coisa coisa) {

        Objects.requireNonNull(
                coisa,
                "O objeto não pode ser null."
        );

        return coisas.remove(coisa);
    }

    // Retorna quantidade de linhas
    public int getLinhas() {
        return linhas;
    }

    // Retorna quantidade de colunas
    public int getColunas() {
        return colunas;
    }
}
