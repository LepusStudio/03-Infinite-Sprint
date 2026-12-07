package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;

public class CenarioFloresta implements Cenario {
    public static final float CHAO = 50f;
    public static final float PORTAO_X_TELA = Corredor.X_TELA + Corredor.FOLGA_PORTAO;

    private final Color tmp = new Color();

    @Override
    public void desenharFundo(Gfx g, float d) {
        float w = Gfx.LARGURA;

        // ceu em faixas
        int faixas = 12;
        float altura = (Gfx.ALTURA - 60f) / faixas;
        for (int i = 0; i < faixas; i++) {
            tmp.set(Cores.CEU_BAIXO).lerp(Cores.CEU_ALTO, i / (float) (faixas - 1));
            g.rect(0, 60f + i * altura, w, altura + 1f, tmp);
        }
        g.rect(492f, 282f, 52f, 52f, Cores.SOL, 0.25f);
        g.rect(500f, 290f, 36f, 36f, Cores.SOL);

        // nuvens (camada muito distante)
        camada(d * 0.05f, 360f, (k, x) -> {
            float y = 270f + (k % 3) * 22f;
            g.rect(x, y, 70f, 14f, Cores.BRANCO, 0.9f);
            g.rect(x + 12f, y + 14f, 40f, 10f, Cores.BRANCO, 0.9f);
        }, w);

        // colinas
        camada(d * 0.10f, 320f, (k, x) -> {
            float extra = (k % 3) * 8f;
            g.rect(x, CHAO, 320f, 44f + extra, Cores.COLINA);
            g.rect(x + 24f, CHAO + 44f + extra, 272f, 14f, Cores.COLINA);
            g.rect(x + 70f, CHAO + 58f + extra, 180f, 12f, Cores.COLINA);
            g.rect(x + 120f, CHAO + 70f + extra, 80f, 8f, Cores.COLINA);
        }, w);

        // arvores distantes
        camada(d * 0.25f, 90f, (k, x) -> pinheiro(g, x, CHAO, 0.8f + (k % 3) * 0.15f, Cores.FOLHA_ESCURA), w);

        // arvores medias
        camada(d * 0.55f, 170f, (k, x) -> {
            if ((k & 1) == 0) pinheiro(g, x, CHAO - 4f, 1.4f + (k % 3) * 0.2f, Cores.FOLHA);
            else arvoreRedonda(g, x, CHAO - 4f, 1.3f + (k % 2) * 0.2f);
        }, w);

        // chao: grama e trilha
        g.rect(0, 0, w, CHAO, Cores.GRAMA);
        g.rect(0, CHAO - 6f, w, 6f, Cores.GRAMA_CLARA);
        g.rect(0, 0, w, 20f, Cores.TERRA);
        g.rect(0, 18f, w, 3f, Cores.TERRA_ESCURA);
        camada(d, 48f, (k, x) -> g.rect(x + (k % 4) * 6f, 6f + (k % 3) * 4f, 6f, 3f, Cores.TERRA_ESCURA), w);

        // vegetacao do primeiro plano
        camada(d * 1.0f, 110f, (k, x) -> {
            switch (k % 4) {
                case 0: // arbusto
                    g.rect(x, 22f, 30f, 12f, Cores.FOLHA_ESCURA);
                    g.rect(x + 4f, 34f, 22f, 8f, Cores.FOLHA);
                    g.rect(x + 10f, 42f, 10f, 4f, Cores.FOLHA_CLARA);
                    break;
                case 1: // flores
                    g.rect(x + 4f, 22f, 2f, 12f, Cores.FOLHA_ESCURA);
                    g.rect(x + 1f, 34f, 8f, 6f, Cores.VERMELHO);
                    g.rect(x + 16f, 22f, 2f, 9f, Cores.FOLHA_ESCURA);
                    g.rect(x + 13f, 31f, 8f, 5f, Cores.AMARELO);
                    break;
                case 2: // pedras pequenas
                    g.rect(x, 22f, 16f, 8f, Cores.PEDRA);
                    g.rect(x + 4f, 30f, 8f, 4f, Cores.PEDRA);
                    g.rect(x + 18f, 22f, 8f, 5f, Cores.PEDRA_ESCURA);
                    break;
                default: // tronco caido
                    g.rect(x, 22f, 34f, 9f, Cores.TRONCO);
                    g.rect(x + 28f, 23f, 6f, 7f, Cores.TRONCO_CLARO);
                    g.rect(x + 6f, 28f, 14f, 2f, Cores.TRONCO_ESCURO);
                    break;
            }
        }, w);
    }

    private interface Item {
        void desenhar(int k, float x);
    }

    private void camada(float offset, float periodo, Item item, float larguraTela) {
        int k0 = (int) Math.floor(offset / periodo);
        int n = (int) (larguraTela / periodo) + 3;
        for (int k = k0; k <= k0 + n; k++) {
            item.desenhar(k, k * periodo - offset);
        }
    }

    private void pinheiro(Gfx g, float x, float base, float e, Color folha) {
        g.rect(x + 8f * e, base, 6f * e, 16f * e, Cores.TRONCO);
        g.rect(x, base + 14f * e, 22f * e, 8f * e, folha);
        g.rect(x + 3f * e, base + 22f * e, 16f * e, 8f * e, folha);
        g.rect(x + 5f * e, base + 30f * e, 12f * e, 8f * e, folha);
        g.rect(x + 8f * e, base + 38f * e, 6f * e, 6f * e, folha);
    }

    private void arvoreRedonda(Gfx g, float x, float base, float e) {
        g.rect(x + 9f * e, base, 7f * e, 22f * e, Cores.TRONCO);
        g.rect(x, base + 20f * e, 26f * e, 14f * e, Cores.FOLHA);
        g.rect(x + 3f * e, base + 34f * e, 20f * e, 8f * e, Cores.FOLHA);
        g.rect(x + 5f * e, base + 24f * e, 8f * e, 6f * e, Cores.FOLHA_CLARA);
    }

    @Override
    public void desenharObstaculo(Gfx g, Obstaculo o, float sx) {
        float x = sx;
        float y = o.getCaixa().y;
        int v = o.getVariante();
        if (o.getTipo() == Obstaculo.Tipo.PULAR) {
            if (v == 0) { // tronco
                g.rect(x, y, 28f, 20f, Cores.TRONCO);
                g.rect(x, y + 14f, 28f, 3f, Cores.TRONCO_ESCURO);
                g.rect(x + 22f, y + 2f, 6f, 16f, Cores.TRONCO_CLARO);
                g.rect(x + 24f, y + 6f, 2f, 6f, Cores.TRONCO);
            } else if (v == 1) { // pedra
                g.rect(x + 2f, y, 24f, 8f, Cores.PEDRA);
                g.rect(x + 4f, y + 8f, 20f, 8f, Cores.PEDRA);
                g.rect(x + 8f, y + 16f, 12f, 6f, Cores.PEDRA);
                g.rect(x + 6f, y + 10f, 6f, 3f, Cores.CINZA_CLARO);
                g.rect(x + 16f, y, 10f, 4f, Cores.PEDRA_ESCURA);
            } else {      // arbusto espinhoso
                g.rect(x, y, 28f, 14f, Cores.FOLHA_ESCURA);
                g.rect(x + 4f, y + 14f, 20f, 8f, Cores.FOLHA);
                g.rect(x + 4f, y + 20f, 2f, 4f, Cores.BRANCO);
                g.rect(x + 13f, y + 22f, 2f, 2f, Cores.BRANCO);
                g.rect(x + 22f, y + 20f, 2f, 4f, Cores.BRANCO);
            }
        } else {
            float topo = y + 40f;
            g.rect(x + 20f, topo, 3f, 300f - topo, Cores.FOLHA_ESCURA);
            if (v == 0) { // galho com folhas
                g.rect(x, y + 6f, 44f, 26f, Cores.FOLHA_ESCURA);
                g.rect(x + 6f, y + 2f, 32f, 14f, Cores.FOLHA);
                g.rect(x + 12f, y + 22f, 10f, 4f, Cores.FOLHA_CLARA);
                g.rect(x + 2f, y + 30f, 40f, 6f, Cores.TRONCO);
            } else {      // colmeia
                g.rect(x + 8f, y + 4f, 28f, 32f, Cores.OURO_ESCURO);
                g.rect(x + 12f, y + 8f, 20f, 6f, Cores.OURO);
                g.rect(x + 12f, y + 18f, 20f, 6f, Cores.OURO);
                g.rect(x + 18f, y + 2f, 8f, 4f, Cores.TRONCO);
                g.rect(x + 18f, y + 8f, 8f, 8f, Cores.PRETO);
                g.rect(x + 2f, y + 14f, 4f, 3f, Cores.AMARELO);
                g.rect(x + 38f, y + 24f, 4f, 3f, Cores.AMARELO);
            }
        }
    }

    public static void desenharPortao(Gfx g, float x, float aberto) {
        float base = CHAO;
        // luz do outro lado, revelada na abertura
        g.rect(x + 18f, base, 80f, 130f, Cores.OURO_CLARO, 0.85f * aberto);
        float folha = 40f * (1f - aberto);
        // folhas do portao
        if (folha > 0.5f) {
            folhaPortao(g, x + 18f, base, folha);
            folhaPortao(g, x + 98f - folha, base, folha);
        }
        // pilares de pedra
        g.rect(x, base, 18f, 150f, Cores.PEDRA);
        g.rect(x + 98f, base, 18f, 150f, Cores.PEDRA);
        g.rect(x - 4f, base + 150f, 26f, 10f, Cores.PEDRA_ESCURA);
        g.rect(x + 94f, base + 150f, 26f, 10f, Cores.PEDRA_ESCURA);
        g.rect(x + 4f, base + 20f, 4f, 100f, Cores.PEDRA_ESCURA);
        g.rect(x + 102f, base + 20f, 4f, 100f, Cores.PEDRA_ESCURA);
        // arco superior
        g.rect(x + 18f, base + 130f, 80f, 14f, Cores.PEDRA_ESCURA);
        // cadeado
        if (aberto < 0.05f) {
            g.rect(x + 52f, base + 56f, 14f, 12f, Cores.OURO);
            g.rect(x + 55f, base + 66f, 8f, 8f, Cores.OURO_ESCURO);
            g.rect(x + 57f, base + 68f, 4f, 4f, Cores.PRETO);
        }
    }

    private static void folhaPortao(Gfx g, float x, float base, float largura) {
        g.rect(x, base, largura, 130f, Cores.CINZA_ESCURO);
        for (float bx = x + 3f; bx < x + largura - 2f; bx += 8f) {
            g.rect(bx, base, 3f, 128f, Cores.CINZA);
        }
        g.rect(x, base + 24f, largura, 4f, Cores.PRETO);
        g.rect(x, base + 96f, largura, 4f, Cores.PRETO);
    }
}