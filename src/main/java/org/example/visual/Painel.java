package org.example.visual; // Pacote responsável pelos elementos gráficos e de interface do jogo

import org.example.CoresTeste;
import org.example.EstiloVisualTeste;

import java.awt.BasicStroke;    // Define a espessura e o estilo das linhas/bordas desenhadas
import java.awt.Font;           // Representa a tipografia (nome, estilo e tamanho) dos textos
import java.awt.FontMetrics;    // Mede largura e altura exatas de um texto em pixels para alinhamento
import java.awt.Graphics2D;     // Contexto gráfico principal para desenhar formas, textos e imagens
import java.awt.Rectangle;      // Representa um retângulo com posição (x, y) e tamanho (width, height)
import java.awt.RenderingHints; // Configurações de qualidade visual (como suavização de serrilhado)
import java.util.Objects;       // Utilitário para validar parâmetros nulos (requireNonNull)

// Classe que desenha o HUD (barra superior com fase, corações de vida e pontuação)
public class Painel {

    static final int LARGURA_CORACAO = 24;
    static final int ALTURA_CORACAO = 21;

    // Atributos imutáveis: a posição da barra na tela e o limite de vidas não mudam durante a partida
    private final Rectangle area;
    private final int vidasMaximas;

    // Estado atual exibido na tela (atualizado a cada ciclo pelo motor do jogo)
    private int pontos;
    private int vidas;
    private int fase;

    // Constantes visuais ("static final" = compartilhadas por toda a classe e imutáveis)
    private static final Font FONTE = new Font("Sanserif", Font.BOLD, 20); // Fonte negrito tamanho 20
    private static final int MARGEM = 20;          // Distância lateral entre os textos e a borda interna
    private static final int RECUO = 4;            // Espaço de respiro entre a barra e a extremidade da tela
    private static final int ESPACO_CORACOES = 8;  // Espaçamento horizontal em pixels entre cada coração

    // Construtor: define onde o painel fica na tela e quantas vidas o jogador pode ter no máximo
    public Painel(Rectangle area, int vidasMaximas) {
        Objects.requireNonNull(area, "A área do painel não pode ser null.");

        if (vidasMaximas <= 0) {
            throw new IllegalArgumentException(
                    "O número máximo de vidas deve ser maior que zero.");
        }

        this.area = new Rectangle(area); // Cópia defensiva: impede que alterações externas movam o painel
        this.vidasMaximas = vidasMaximas;
        this.vidas = vidasMaximas;       // O jogador sempre inicia com a vida cheia
        this.fase = 1;                   // O jogo sempre inicia na fase 1
    }

    // Recebe os dados atualizados do jogo e garante que nunca fiquem fora de limites válidos
    // (o Painel apenas exibe os valores; a regra de perder vida ou ganhar ponto fica fora dele)
    public void atualizar(int pontos, int vidas, int fase) {
        this.pontos = Math.max(0, pontos);                            // Impede pontuação negativa (mínimo 0)
        this.vidas = Math.max(0, Math.min(vidas, vidasMaximas));      // Mantém vidas entre 0 e vidasMaximas
        this.fase = Math.max(1, fase);                                // Impede número de fase menor que 1
    }

    // Renderiza toda a barra de status na tela
    public void desenhar(Graphics2D g) {
        // Cria uma cópia isolada do pincel gráfico (g2) para que mudanças de cor, fonte ou traço
        // feitas aqui dentro não afetem o desenho do labirinto ou dos personagens depois
        Graphics2D g2 = (Graphics2D) g.create();

        try {
            // Ativa o anti-aliasing para deixar os cantos arredondados e as letras suaves (sem serrilhado)
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Calcula o retângulo interno descontando o RECUO de todos os lados
            int x = area.x + RECUO;
            int y = area.y + RECUO;
            int largura = area.width - 2 * RECUO;   // Desconta recuo da esquerda e da direita
            int altura = area.height - 2 * RECUO;   // Desconta recuo de cima e de baixo

            // 1. Desenha o fundo da barra com cantos arredondados (raio 14x14)
            g2.setColor(CoresTeste.FUNDO_LABIRINTO);
            g2.fillRoundRect(x, y, largura, altura, 14, 14);

            // 2. Desenha a linha de contorno ao redor da barra com espessura de 2 pixels
            g2.setColor(CoresTeste.BORDA_TELA);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(x, y, largura, altura, 14, 14);

            // 3. Configura a fonte e calcula a altura exata para centralizar os textos verticalmente
            g2.setFont(FONTE);
            FontMetrics fm = g2.getFontMetrics();
            // O Java desenha textos a partir da linha de base (baseline), por isso soma-se fm.getAscent()
            int yTexto = y + (altura - fm.getHeight()) / 2 + fm.getAscent();

            // 4. Desenha o número da fase alinhado à esquerda
            g2.setColor(CoresTeste.TEXTO);
            g2.drawString("FASE " + fase, x + MARGEM, yTexto);

            // 5. Desenha a pontuação alinhada à direita (subtrai a largura exata da frase em pixels)
            String textoPontos = "PONTOS " + pontos;
            g2.setColor(CoresTeste.PONTUACAO);
            g2.drawString(textoPontos, x + largura - MARGEM - fm.stringWidth(textoPontos), yTexto);

            // 6. Calcula a largura total ocupada por todos os corações + os espaços entre eles
            int larguraCoracao = LARGURA_CORACAO;
            int totalCoracoes = vidasMaximas * larguraCoracao
                    + (vidasMaximas - 1) * ESPACO_CORACOES; // Se há N corações, existem N - 1 espaços entre eles

            // Calcula o ponto inicial (x, y) para centralizar o bloco de corações no meio da barra
            int xCoracao = x + (largura - totalCoracoes) / 2;
            int yCoracao = y + (altura - ALTURA_CORACAO) / 2;

            // 7. Percorre todas as vidas máximas e desenha cada coração lado a lado
            for (int i = 0; i < vidasMaximas; i++) {
                // "i < vidas" retorna true (coração cheio) enquanto houver vida, e false (vazio) para vidas perdidas
                EstiloVisualTeste.desenharCoracaoPixel(
                        g2,
                        xCoracao + i * (larguraCoracao + ESPACO_CORACOES),
                        yCoracao,
                        i < vidas
                );
            }

        } finally {
            // Libera os recursos de memória da cópia g2 ao terminar o desenho (mesmo se ocorrer erro)
            g2.dispose();
        }
    }
}