package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;

public class PerguntaPainel {
    public enum Resultado { ACERTOU, ERROU, TEMPO }

    public static final float TEMPO_LIMITE = 5f;

    private final Pergunta pergunta;
    private float tempoRestante = TEMPO_LIMITE;
    private int selecionada;
    private Resultado resultado;

    public PerguntaPainel(Pergunta pergunta) {
        this.pergunta = pergunta;
    }

    public boolean terminou() { return resultado != null; }
    public Resultado getResultado() { return resultado; }

    public void atualizar(float dt) {
        if (resultado != null) return;
        tempoRestante -= dt;
        int n = Pergunta.NUM_ALTERNATIVAS;
        if (Teclado.cima()) selecionada = (selecionada + n - 1) % n;
        if (Teclado.baixo()) selecionada = (selecionada + 1) % n;
        if (Teclado.confirmar()) {
            resultado = selecionada == pergunta.getIndiceCorreto() ? Resultado.ACERTOU : Resultado.ERROU;
            return;
        }
        if (tempoRestante <= 0f) {
            tempoRestante = 0f;
            resultado = Resultado.TEMPO;
        }
    }

    public void desenhar(Gfx g) {
        g.rect(0, 0, Gfx.LARGURA, Gfx.ALTURA, Cores.PRETO, 0.55f);
        g.rect(28f, 12f, 400f, 232f, Cores.CINZA_ESCURO);
        g.borda(28f, 12f, 400f, 232f, 2f, Cores.CINZA_CLARO);

        float ratio = Math.max(0f, tempoRestante / TEMPO_LIMITE);
        Color cor = ratio > 0.5f ? Cores.VERDE : (ratio > 0.25f ? Cores.AMARELO : Cores.VERMELHO);
        g.texto("PERGUNTA", 40f, 238f, Gfx.TXT, Cores.OURO);
        g.texto("TEMPO: " + (Math.round(tempoRestante * 10f) / 10f) + "s", 360f, 238f, Gfx.TXT, Cores.BRANCO);
        g.rect(40f, 212f, 376f, 10f, Cores.PRETO);
        g.rect(41f, 213f, 374f * ratio, 8f, cor);

        g.textoQuebradoAjustado(pergunta.getEnunciado(), 40f, 204f, 376f, 38f, Gfx.TXT_M, Cores.BRANCO);

        for (int i = 0; i < Pergunta.NUM_ALTERNATIVAS; i++) {
            float y = 140f - i * 26f;
            boolean sel = i == selecionada;
            g.rect(40f, y, 376f, 22f, sel ? Cores.CORR_AZUL : Cores.PRETO, sel ? 0.95f : 0.45f);
            g.borda(40f, y, 376f, 22f, 2f, sel ? Cores.OURO : Cores.CINZA);
            String rotulo = (char) ('A' + i) + ") " + pergunta.getAlternativa(i);
            g.textoAjustado((sel ? "> " : "  ") + rotulo, 48f, y + 17f, 360f, Gfx.TXT_M, sel ? Cores.OURO_CLARO : Cores.BRANCO);
        }
    }
}