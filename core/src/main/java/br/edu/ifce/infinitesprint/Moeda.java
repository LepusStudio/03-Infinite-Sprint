package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Moeda {
    public static final float TAMANHO = 14f;

    private final Rectangle caixa;
    private final float fase;
    private boolean coletada;

    public Moeda(float x, float y, float fase) {
        this.caixa = new Rectangle(x, y, TAMANHO, TAMANHO);
        this.fase = fase;
    }

    public Rectangle getCaixa() {
        return caixa;
    }

    public boolean isColetada() {
        return coletada;
    }

    public void coletar() {
        coletada = true;
    }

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
        float w = Math.max(3f, TAMANHO * (0.25f + 0.75f * s));
        float cx = sx + TAMANHO / 2f;
        g.rect(cx - w / 2f, y, w, TAMANHO, Cores.OURO_ESCURO);
        g.rect(cx - w / 2f + 1f, y + 1f, w - 2f, TAMANHO - 2f, Cores.OURO);
        if (w > 7f) {
            g.rect(cx - 1f, y + 3f, 2f, TAMANHO - 6f, Cores.OURO_CLARO);
        }
    }
}