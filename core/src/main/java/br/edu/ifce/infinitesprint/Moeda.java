package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Moeda {
    public static final float TAMANHO = 8f;

    private final Rectangle caixa;
    private final float fase;
    private boolean coletada;

    public Moeda(float x, float y, float fase) {
        this.caixa = new Rectangle(x, y, TAMANHO, TAMANHO);
        this.fase = fase;
    }

    public Rectangle getCaixa() { return caixa; }
    public boolean isColetada() { return coletada; }
    public void coletar() { coletada = true; }

    public void desenhar(Gfx g, float sx, float t) {
        if (coletada) {
            return;
        }
        desenharMoeda(g, sx, caixa.y, t, fase);
    }

    public static void desenharIcone(Gfx g, float x, float y, float t) {
        desenharMoeda(g, x, y, t, 0f);
    }

    private static void desenharMoeda(Gfx g, float sx, float y, float t, float fase) {
        float s = Math.abs(MathUtils.cos(t * 5f + fase));
        float w = Math.max(2f, Math.round(TAMANHO * (0.25f + 0.75f * s)));
        float cx = Math.round(sx + TAMANHO / 2f);
        float x0 = cx - Math.round(w / 2f);
        g.rect(x0, Math.round(y), w, TAMANHO, Cores.PRETO);
        g.rect(x0 + 1f, Math.round(y) + 1f, Math.max(0f, w - 2f), TAMANHO - 2f, Cores.OURO);
        if (w > 5f) {
            g.rect(cx - 1f, Math.round(y) + 2f, 1f, TAMANHO - 4f, Cores.OURO_CLARO);
        }
    }
}