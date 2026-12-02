package org.example.mapa;

// record cria uma classe imutável para guardar dados: gera automaticamente atributos final,
// construtor, equals(), hashCode(), toString() e os métodos de leitura linha() e coluna()
    public record Posicao(int linha, int coluna) {

    // Construtor do record: valida antes de salvar os valores nos atributos
        public Posicao {
            if (linha < 0 || coluna < 0) { //Impede coordenadas negativas
                throw new IllegalArgumentException(
                        "As coordenadas não podem ser negativas."
                );
            }
        }
    }


