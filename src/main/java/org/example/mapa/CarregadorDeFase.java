
package org.example.mapa;

import org.example.entidades.Coisa;
import org.example.fabrica.FabricaDeCoisas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import java.nio.charset.StandardCharsets;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CarregadorDeFase {

    // Referência à fábrica (padrão Factory) que sabe instanciar os objetos a partir de caracteres
    private final FabricaDeCoisas fabrica;


    // Construtor: recebe a fábrica responsável pela criação dos objetos

    public CarregadorDeFase(FabricaDeCoisas fabrica) {

        this.fabrica = Objects.requireNonNull(
                fabrica,
                "A fábrica de coisas não pode ser null."
        );
    }


    // Método principal: carrega um arquivo e retorna um Mapa

    public Mapa carregar(String nomeDoArquivo) {
        // isBlank() verifica se a string está vazia ("") ou contém apenas espaços em branco ("   ")
        if (nomeDoArquivo == null || nomeDoArquivo.isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do arquivo não pode ser vazio."
            );
        }

        // Monta o caminho dentro da pasta src/main/resources/fases/
        String caminho = "/fases/" + nomeDoArquivo;

        // Carrega o arquivo como fluxo de bytes a partir do classpath (funciona mesmo após empacotar em .jar)

        InputStream input = getClass().getResourceAsStream(caminho);

        if (input == null) {

            throw new IllegalArgumentException(
                    "Arquivo de fase não encontrado: " + caminho
            );
        }

        List<String> linhasArquivo = new ArrayList<>();

        // Try-with-resources: abre o leitor de texto em UTF-8 e garante o fechamento automático do recurso

        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                input,
                                StandardCharsets.UTF_8
                        )
                )
        ) {

            // Lê o arquivo linha por linha até atingir o fim (quando readLine retorna null)
            String linha;

            while ((linha = reader.readLine()) != null) {

                linhasArquivo.add(linha);
            }

        } catch (IOException e) {

            // Encapsula erro de entrada/saída em uma exceção não checada mantendo a causa original
            throw new IllegalStateException(
                    "Erro ao ler o arquivo de fase: " + nomeDoArquivo,
                    e
            );
        }

        // Valida toda a estrutura antes de criar os objetos

        int linhas = linhasArquivo.size();

        // Valida regras do arquivo antes de alocar memória para matrizes e objetos
        int colunas = validarArquivo(linhasArquivo, nomeDoArquivo);

        boolean[][] paredes = new boolean[linhas][colunas];

        List<Coisa> coisas = new ArrayList<>();

        Posicao posicaoInicial = null;


        // Percorre cada linha e cada caractere (coluna) do texto lido

        for (int linha = 0; linha < linhas; linha++) {

            String conteudoLinha = linhasArquivo.get(linha);

            for (int coluna = 0; coluna < colunas; coluna++) {

                char simbolo = conteudoLinha.charAt(coluna);    // Pega o caractere na coordenada atual

                switch (simbolo) {

                    case '#' -> {

                        // Marca célula como parede

                        paredes[linha][coluna] = true;
                    }

                    case 'J' -> {

                        // Registra onde o jogador nasce

                        posicaoInicial = new Posicao(linha, coluna);
                        // O chão sob o jogador é livre
                        paredes[linha][coluna] = false;
                    }

                    case ' ' -> {

                        // Espaço vazio representa corredor livre

                        paredes[linha][coluna] = false;
                    }

                    case '.', '^', 'S', 'I' -> {

                        paredes[linha][coluna] = false; // Chão sob os objetos também é livre

                        // Delega à fábrica a criação da subclasse correta de Coisa
                        Coisa coisa = fabrica.criar(
                                simbolo,
                                linha,
                                coluna
                        );

                        // Garante que a fábrica cumpriu o contrato e não retornou null
                        if (coisa == null) {

                            throw new IllegalStateException(
                                    "A fábrica retornou null para o símbolo '"
                                            + simbolo + "' na posição ("
                                            + linha + ", " + coluna + ")."
                            );
                        }

                        // Garante que o objeto foi criado exatamente na coordenada solicitada
                        if (coisa.getLinha() != linha
                                || coisa.getColuna() != coluna) {

                            throw new IllegalStateException(
                                    "A fábrica criou um objeto na posição incorreta."
                            );
                        }

                        coisas.add(coisa);  // Adiciona o objeto validado à lista da fase
                    }

                    default -> {

                        // Proteção extra caso algum símbolo não previsto passe pela validação

                        throw new IllegalArgumentException(
                                "Símbolo inválido encontrado: " + simbolo
                        );
                    }
                }
            }
        }

        // Instancia e retorna o Mapa completo e imutável em sua estrutura

        return new Mapa(
                paredes,
                coisas,
                posicaoInicial
        );
    }


    // Valida formato retangular, caracteres permitidos e unicidade de jogador e saída

    private int validarArquivo(
            List<String> linhasArquivo,
            String nomeDoArquivo
    ) {

        if (linhasArquivo.isEmpty()) {

            throw new IllegalArgumentException(
                    "O arquivo de fase está vazio: " + nomeDoArquivo
            );
        }

        // Usa o tamanho da primeira linha como referência de largura para todo o mapa
        int colunas = linhasArquivo.get(0).length();

        if (colunas == 0) {

            throw new IllegalArgumentException(
                    "O mapa não pode possuir zero colunas."
            );
        }

        int quantidadeJogadores = 0;
        int quantidadeSaidas = 0;


        for (int linha = 0; linha < linhasArquivo.size(); linha++) {

            String conteudo = linhasArquivo.get(linha);

            // Verifica se todas as linhas possuem o mesmo tamanho

            // Garante que todas as linhas tenham exatamente a mesma quantidade de caracteres
            if (conteudo.length() != colunas) {

                throw new IllegalArgumentException(
                        "Mapa não retangular. Linha " + linha
                                + " possui " + conteudo.length()
                                + " colunas, mas deveria possuir " + colunas + "."
                );
            }


            // Valida caractere por caractere e contabiliza elementos obrigatórios

            for (int coluna = 0; coluna < colunas; coluna++) {

                char simbolo = conteudo.charAt(coluna);

                switch (simbolo) {

                    // Caracteres válidos que podem aparecer zero ou várias vezes
                    case '#' -> {
                        // Parede: caractere válido
                    }

                    case ' ' -> {
                        // Chão vazio: caractere válido
                    }

                    case '.' -> {
                        // Ponto: caractere válido
                    }

                    case '^' -> {
                        // Espinho: caractere válido
                    }

                    case 'I' -> {
                        // Inimigo: caractere válido
                    }

                    case 'J' -> {

                        quantidadeJogadores++;      // Conta quantos jogadores existem no arquivo
                    }

                    case 'S' -> {

                        quantidadeSaidas++;     // Conta quantas saídas existem no arquivo
                    }

                    default -> {

                        throw new IllegalArgumentException(
                                "Caractere inválido '" + simbolo
                                        + "' na posição (" + linha
                                        + ", " + coluna + ")."
                        );
                    }
                }
            }
        }


        // Regras de negócio da fase: precisa haver obrigatoriamente 1 jogador e 1 saída

        if (quantidadeJogadores != 1) {

            throw new IllegalArgumentException(
                    "A fase deve possuir exatamente um jogador (J). "
                            + "Encontrados: " + quantidadeJogadores
            );
        }


        // Exige exatamente uma saída

        if (quantidadeSaidas != 1) {

            throw new IllegalArgumentException(
                    "A fase deve possuir exatamente uma saída (S). "
                            + "Encontradas: " + quantidadeSaidas
            );
        }

        return colunas;
    }
}
