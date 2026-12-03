package org.example.visual;

import java.awt.Color;

// Central oficial de cores do projeto Labirinto SP
public final class Cores {

    // Paleta principal das telas e do labirinto
    public static final Color FUNDO = Color.decode("#0B1026");
    public static final Color PAREDE = Color.decode("#35206D");

    // Cores das paredes do labirinto
    public static final Color PAREDE_CLARA = Color.decode("#0B4B6B");
    public static final Color PAREDE_BORDA = Color.decode("#36DDF2");
    public static final Color PAREDE_SOMBRA = Color.decode("#1E1145");
    public static final Color DESTAQUE = Color.decode("#7045C5");
    public static final Color BORDA_TELA = Color.decode("#4C32A8");

    // Cores do personagem futurista alvinegro
    public static final Color JOGADOR = Color.decode("#36DDF2");
    public static final Color JOGADOR_CONTORNO = Color.decode("#11131A");
    public static final Color JOGADOR_BRANCO = Color.decode("#F4F4F4");

    public static final Color PONTUACAO = Color.decode("#FFE16B");

    // Cores das moedas e itens coletáveis
    // Cores das moedas e itens coletáveis
    public static final Color PONTO =
            Color.decode("#FF8A00");

    public static final Color PONTO_CONTORNO =
            Color.decode("#0B1026");

    public static final Color PONTO_BRILHO =
            Color.decode("#FFF2D6");

    // Aura luminosa com transparência
    public static final Color PONTO_AURA =
            new Color(255, 138, 0, 95);


    public static final Color INIMIGO = Color.decode("#FF304F");
    public static final Color ESPINHO = Color.decode("#E53935");
    public static final Color ESPINHO_CONTORNO = Color.decode("#7F1D1D");


    // Cores do portal de saída

    public static final Color SAIDA =
            Color.decode("#65489F");

    public static final Color SAIDA_INTERIOR =
            Color.decode("#17132F");

    public static final Color SAIDA_PORTA =
            Color.decode("#B9A7E8");

    public static final Color SAIDA_DETALHE =
            Color.decode("#FFF4D6");


    // Elementos de UI e botoes
    public static final Color BOTAO_NORMAL = Color.decode("#168CAB");
    public static final Color BOTAO_HOVER = Color.decode("#36DDF2");
    public static final Color BOTAO_ERRO = Color.decode("#C83E69");
    public static final Color TEXTO = Color.decode("#FFFFFF");
    public static final Color TEXTO_SUAVE = Color.decode("#C8C2E8");

    // Cores dos 4 botoes do menu inicial
    public static final Color BTN_JOGAR_FUNDO = Color.decode("#621DC9");
    public static final Color BTN_JOGAR_BORDA = Color.decode("#C07BFF");
    public static final Color BTN_FASES_FUNDO = Color.decode("#0B4B6B");
    public static final Color BTN_FASES_BORDA = Color.decode("#36DDF2");
    public static final Color BTN_CONFIG_FUNDO = Color.decode("#1C154D");
    public static final Color BTN_CONFIG_BORDA = Color.decode("#7045C5");
    public static final Color BTN_SAIR_FUNDO = Color.decode("#591032");
    public static final Color BTN_SAIR_BORDA = Color.decode("#C83E69");

    // Fases bloqueadas, fundo do labirinto e caixa de pausa
    public static final Color FASE_BLOQUEADA_FUNDO = Color.decode("#1F1A42");
    public static final Color FASE_BLOQUEADA_BORDA = Color.decode("#6F6199");
    public static final Color CADEADO = Color.decode("#8E82B5");
    public static final Color FUNDO_LABIRINTO = new Color(11, 16, 38, 225);
    public static final Color FUNDO_PAUSA = new Color(8, 10, 26, 200);
    public static final Color CAIXA_PAUSA = Color.decode("#16153D");

    private Cores() {
    }
}