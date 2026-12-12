package br.edu.ifce.infinitesprint;

public class CenarioFloresta implements Cenario {
    public static final float CHAO = 70f;
    public static final float LARGURA_TILE = 212f;
    public static final float PORTAO_X_TELA = Corredor.X_TELA + Corredor.FOLGA_PORTAO;

    private static final float Y_FUNDO = 92f;   // fundo: 124 px de altura (y 92..216)
    private static final float Y_CHAO = 48f;    // chao: 44 px de altura (y 48..92)

    @Override
    public float getChaoY() {
        return CHAO;
    }

    @Override
    public void desenharFundo(Gfx g, float d) {
        float offFundo = (d * 0.5f) % LARGURA_TILE;
        float offChao = d % LARGURA_TILE;
        for (int k = 0; k < 3; k++) {
            g.desenhar(g.assets.florestaFundo, -offFundo + k * LARGURA_TILE, Y_FUNDO);
            g.desenhar(g.assets.florestaChao, -offChao + k * LARGURA_TILE, Y_CHAO);
        }
        // barras cinzas
        g.rect(0f, 216f, Gfx.LARGURA, 40f, Cores.FUNDO);
        g.rect(0f, 0f, Gfx.LARGURA, 48f, Cores.FUNDO);
    }

    @Override
    public void desenharObstaculo(Gfx g, Obstaculo o, float sx) {
        float x = Math.round(sx);
        float y = Math.round(o.getCaixa().y);
        int v = o.getVariante();
        if (o.getTipo() == Obstaculo.Tipo.PULAR) {
            g.rect(x + 1f, y - 1f, 15f, 1f, Cores.PRETO, 0.3f);
            if (v == 0) {          // tronco
                g.rect(x, y, 16f, 11f, Cores.TRONCO);
                g.rect(x, y + 8f, 16f, 2f, Cores.TRONCO_ESCURO);
                g.rect(x + 12f, y + 1f, 4f, 9f, Cores.TRONCO_CLARO);
                g.rect(x + 13f, y + 3f, 1f, 4f, Cores.TRONCO);
            } else if (v == 1) {   // pedra
                g.rect(x + 1f, y, 14f, 5f, Cores.PEDRA);
                g.rect(x + 2f, y + 5f, 12f, 5f, Cores.PEDRA);
                g.rect(x + 4f, y + 10f, 8f, 4f, Cores.PEDRA);
                g.rect(x + 3f, y + 6f, 3f, 2f, Cores.CINZA_CLARO);
                g.rect(x + 9f, y, 6f, 2f, Cores.PEDRA_ESCURA);
            } else {               // arbusto espinhoso
                g.rect(x, y, 16f, 8f, Cores.FOLHA_ESCURA);
                g.rect(x + 2f, y + 8f, 12f, 6f, Cores.FOLHA);
                g.rect(x + 2f, y + 12f, 1f, 2f, Cores.BRANCO);
                g.rect(x + 7f, y + 13f, 1f, 1f, Cores.BRANCO);
                g.rect(x + 12f, y + 12f, 1f, 2f, Cores.BRANCO);
            }
        } else {
            float topo = y + 22f;
            g.rect(x + 11f, topo, 2f, 216f - topo, Cores.FOLHA_ESCURA);
            if (v == 0) {          // galho com folhas
                g.rect(x, y + 3f, 24f, 15f, Cores.FOLHA_ESCURA);
                g.rect(x + 3f, y + 1f, 18f, 8f, Cores.FOLHA);
                g.rect(x + 7f, y + 12f, 6f, 2f, Cores.FOLHA_CLARA);
                g.rect(x + 1f, y + 17f, 22f, 3f, Cores.TRONCO);
            } else {               // colmeia
                g.rect(x + 4f, y + 2f, 16f, 18f, Cores.OURO_ESCURO);
                g.rect(x + 6f, y + 5f, 12f, 3f, Cores.OURO);
                g.rect(x + 6f, y + 11f, 12f, 3f, Cores.OURO);
                g.rect(x + 10f, y + 1f, 4f, 2f, Cores.TRONCO);
                g.rect(x + 10f, y + 4f, 4f, 4f, Cores.PRETO);
                g.rect(x + 1f, y + 8f, 2f, 2f, Cores.AMARELO);
                g.rect(x + 21f, y + 14f, 2f, 2f, Cores.AMARELO);
            }
        }
    }

    public static void desenharPortao(Gfx g, float x, float aberto) {
        float base = 62f;
        g.rect(x + 12f, base, 48f, 80f, Cores.OURO_CLARO, 0.85f * aberto);
        float folha = 24f * (1f - aberto);
        if (folha > 0.5f) {
            folhaPortao(g, x + 12f, base, folha);
            folhaPortao(g, x + 60f - folha, base, folha);
        }
        g.rect(x, base, 12f, 96f, Cores.PEDRA);
        g.rect(x + 60f, base, 12f, 96f, Cores.PEDRA);
        g.rect(x - 2f, base + 96f, 16f, 6f, Cores.PEDRA_ESCURA);
        g.rect(x + 58f, base + 96f, 16f, 6f, Cores.PEDRA_ESCURA);
        g.rect(x + 2f, base + 10f, 2f, 70f, Cores.PEDRA_ESCURA);
        g.rect(x + 66f, base + 10f, 2f, 70f, Cores.PEDRA_ESCURA);
        g.rect(x + 12f, base + 80f, 48f, 8f, Cores.PEDRA_ESCURA);
        if (aberto < 0.05f) {
            g.rect(x + 32f, base + 34f, 8f, 7f, Cores.OURO);
            g.rect(x + 34f, base + 41f, 4f, 5f, Cores.OURO_ESCURO);
            g.rect(x + 35f, base + 36f, 2f, 2f, Cores.PRETO);
        }
    }

    private static void folhaPortao(Gfx g, float x, float base, float largura) {
        g.rect(x, base, largura, 80f, Cores.CINZA_ESCURO);
        for (float bx = x + 2f; bx < x + largura - 1f; bx += 5f) {
            g.rect(bx, base, 2f, 78f, Cores.CINZA);
        }
        g.rect(x, base + 14f, largura, 2f, Cores.PRETO);
        g.rect(x, base + 60f, largura, 2f, Cores.PRETO);
    }
}