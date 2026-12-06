package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;

public class CenarioCorredor implements Cenario {
    public static final float CHAO = 50f;
    private static final float SEGMENTO = 600f;

    @Override
    public void desenharFundo(Gfx g, float d) {
        float w = Gfx.LARGURA;
        g.rect(0, CHAO, w, 250f, Cores.PAREDE_CORREDOR);
        g.rect(0, CHAO, w, 12f, Cores.PAREDE_ESCURA);
        g.rect(0, 300f, w, 60f, Cores.TETO);
        g.rect(0, 296f, w, 4f, Cores.PAREDE_ESCURA);

        // piso
        g.rect(0, 0, w, CHAO, Cores.PISO_CLARO);
        int k0 = (int) Math.floor(d / 40f);
        for (int k = k0; k <= k0 + 17; k++) {
            if ((k & 1) == 0) g.rect(k * 40f - d, 0, 40f, CHAO - 4f, Cores.PISO_ESCURO);
        }
        g.rect(0, CHAO - 4f, w, 4f, Cores.PAREDE_ESCURA);

        // luzes do teto
        int kl = (int) Math.floor(d / 160f);
        for (int k = kl; k <= kl + 5; k++) {
            float x = k * 160f - d + 40f;
            g.rect(x - 10f, 270f, 100f, 26f, Cores.AMARELO, 0.12f);
            g.rect(x, 303f, 80f, 7f, Cores.BRANCO);
        }

        int k0s = (int) Math.floor(d / SEGMENTO);
        for (int k = k0s; k <= k0s + 2; k++) {
            float bx = k * SEGMENTO - d;
            boolean alt = (k & 1) == 0;
            janela(g, bx + 20f);
            armarios(g, bx + 160f, alt ? Cores.ARMARIO_AZUL : Cores.VERDE);
            porta(g, bx + 280f, alt ? Cores.MADEIRA : Cores.MADEIRA_ESCURA);
            janela(g, bx + 380f);
            avisos(g, bx + 520f);
        }
    }

    private void janela(Gfx g, float x) {
        float y = 170f;
        g.rect(x - 4f, y - 6f, 108f, 6f, Cores.PAREDE_ESCURA);
        g.rect(x, y, 100f, 84f, Cores.BRANCO);
        g.rect(x + 4f, y + 4f, 92f, 76f, Cores.VIDRO);
        g.rect(x + 14f, y + 4f, 18f, 26f, Cores.FOLHA);
        g.rect(x + 20f, y + 4f, 6f, 16f, Cores.TRONCO);
        g.rect(x + 60f, y + 50f, 26f, 8f, Cores.BRANCO, 0.8f);
        g.rect(x + 48f, y + 4f, 4f, 76f, Cores.BRANCO);
        g.rect(x + 4f, y + 40f, 92f, 4f, Cores.BRANCO);
    }

    private void armarios(Gfx g, float x, Color cor) {
        float y = CHAO + 12f;
        for (int i = 0; i < 3; i++) {
            float lx = x + i * 28f;
            g.rect(lx, y, 26f, 110f, cor);
            g.rect(lx, y, 2f, 110f, Cores.PRETO, 0.25f);
            for (int v = 0; v < 3; v++) g.rect(lx + 5f, y + 92f - v * 5f, 16f, 2f, Cores.PRETO, 0.35f);
            g.rect(lx + 20f, y + 50f, 3f, 9f, Cores.CINZA_CLARO);
        }
    }

    private void porta(Gfx g, float x, Color cor) {
        float y = CHAO + 12f;
        g.rect(x - 4f, y, 68f, 126f, Cores.MADEIRA_ESCURA);
        g.rect(x, y, 60f, 120f, cor);
        g.rect(x + 14f, y + 74f, 32f, 32f, Cores.VIDRO);
        g.rect(x + 28f, y + 74f, 3f, 32f, Cores.BRANCO);
        g.rect(x + 8f, y + 10f, 44f, 50f, Cores.PRETO, 0.12f);
        g.rect(x + 48f, y + 52f, 5f, 5f, Cores.OURO);
        g.rect(x + 8f, y + 132f, 44f, 10f, Cores.ARMARIO_AZUL);
    }

    private void avisos(Gfx g, float x) {
        float y = 190f;
        g.rect(x, y, 64f, 46f, Cores.MADEIRA_ESCURA);
        g.rect(x + 3f, y + 3f, 58f, 40f, Cores.CORTICA);
        g.rect(x + 8f, y + 22f, 16f, 16f, Cores.BRANCO);
        g.rect(x + 30f, y + 8f, 14f, 18f, Cores.AMARELO);
        g.rect(x + 40f, y + 26f, 16f, 12f, Cores.BRANCO);
        g.rect(x + 14f, y + 36f, 4f, 4f, Cores.VERMELHO);
    }

    @Override
    public void desenharObstaculo(Gfx g, Obstaculo o, float sx) {
        float x = sx;
        float y = o.getCaixa().y;
        int v = o.getVariante();
        if (o.getTipo() == Obstaculo.Tipo.PULAR) {
            if (v == 0) { // pilha de livros
                g.rect(x, y, 28f, 8f, Cores.VERMELHO);
                g.rect(x + 2f, y + 8f, 24f, 8f, Cores.AZUL);
                g.rect(x + 4f, y + 16f, 20f, 8f, Cores.VERDE);
                g.rect(x + 2f, y + 3f, 24f, 2f, Cores.BRANCO);
            } else if (v == 1) { // balde
                g.rect(x + 3f, y, 22f, 20f, Cores.CINZA);
                g.rect(x, y + 18f, 28f, 4f, Cores.CINZA_CLARO);
                g.rect(x + 5f, y + 20f, 18f, 3f, Cores.AZUL);
                g.rect(x + 6f, y + 4f, 3f, 12f, Cores.CINZA_CLARO);
            } else {      // placa de piso molhado
                g.rect(x + 2f, y, 24f, 5f, Cores.AMARELO);
                g.rect(x + 5f, y + 5f, 18f, 6f, Cores.AMARELO);
                g.rect(x + 8f, y + 11f, 12f, 7f, Cores.AMARELO);
                g.rect(x + 11f, y + 18f, 6f, 6f, Cores.AMARELO);
                g.rect(x + 13f, y + 8f, 2f, 7f, Cores.PRETO);
            }
        } else {
            float topo = y + 40f;
            g.rect(x + 4f, topo, 2f, 300f - topo, Cores.CINZA_ESCURO);
            g.rect(x + 38f, topo, 2f, 300f - topo, Cores.CINZA_ESCURO);
            if (v == 0) { // faixa pendurada
                g.rect(x, y + 6f, 44f, 32f, Cores.VERMELHO);
                g.rect(x + 4f, y + 20f, 36f, 3f, Cores.BRANCO);
                g.rect(x + 4f, y + 28f, 24f, 3f, Cores.BRANCO);
            } else {      // projetor pendurado
                g.rect(x, y + 10f, 44f, 22f, Cores.CINZA_ESCURO);
                g.rect(x + 2f, y + 12f, 40f, 4f, Cores.CINZA);
                g.rect(x + 30f, y + 14f, 10f, 10f, Cores.AZUL);
                g.rect(x + 33f, y + 17f, 4f, 4f, Cores.BRANCO);
            }
        }
    }
}