package br.edu.ifce.infinitesprint;

public class CenarioCorredor implements Cenario {
    public static final float LARGURA_IMAGEM = 1536f;
    public static final float CHAO = 60f;

    @Override
    public float getChaoY() {
        return CHAO;
    }

    @Override
    public void desenharFundo(Gfx g, float d) {
        float off = ((d - Corredor.X_TELA) % LARGURA_IMAGEM + LARGURA_IMAGEM) % LARGURA_IMAGEM;
        g.desenhar(g.assets.corredor, -off, 0f);
        g.desenhar(g.assets.corredor, -off + LARGURA_IMAGEM, 0f);
    }

    @Override
    public void desenharObstaculo(Gfx g, Obstaculo o, float sx) {
        float x = Math.round(sx);
        float y = Math.round(o.getCaixa().y);
        int v = o.getVariante();
        if (o.getTipo() == Obstaculo.Tipo.PULAR) {
            g.rect(x + 1f, y - 1f, 15f, 1f, Cores.PRETO, 0.3f);
            if (v == 0) {          // pilha de livros
                g.rect(x, y, 16f, 5f, Cores.CORR_VERMELHO);
                g.rect(x + 1f, y + 5f, 14f, 5f, Cores.CORR_AZUL);
                g.rect(x + 2f, y + 10f, 12f, 4f, Cores.VERDE);
                g.rect(x + 1f, y + 2f, 14f, 1f, Cores.CORR_CREME);
            } else if (v == 1) {   // balde
                g.rect(x + 2f, y, 12f, 11f, Cores.CORR_ARMARIO);
                g.rect(x, y + 10f, 16f, 2f, Cores.CINZA_CLARO);
                g.rect(x + 3f, y + 12f, 10f, 2f, Cores.CORR_AZUL);
                g.rect(x + 3f, y + 2f, 2f, 7f, Cores.BRANCO);
            } else {               // placa de piso molhado
                g.rect(x + 1f, y, 14f, 3f, Cores.AMARELO);
                g.rect(x + 3f, y + 3f, 10f, 4f, Cores.AMARELO);
                g.rect(x + 5f, y + 7f, 6f, 4f, Cores.AMARELO);
                g.rect(x + 7f, y + 11f, 2f, 3f, Cores.AMARELO);
                g.rect(x + 7f, y + 4f, 2f, 4f, Cores.PRETO);
            }
        } else {
            float base = y;
            float topo = base + 22f;
            g.rect(x + 3f, topo, 1f, 216f - topo, Cores.CINZA_ESCURO);
            g.rect(x + 20f, topo, 1f, 216f - topo, Cores.CINZA_ESCURO);
            if (v == 0) {          // faixa pendurada
                g.rect(x, base + 2f, 24f, 18f, Cores.CORR_VERMELHO);
                g.rect(x + 2f, base + 11f, 20f, 2f, Cores.CORR_CREME);
                g.rect(x + 2f, base + 15f, 12f, 2f, Cores.CORR_CREME);
                g.borda(x, base + 2f, 24f, 18f, 1f, Cores.CORR_PORTA_BORDA);
            } else {               // projetor pendurado
                g.rect(x, base + 5f, 24f, 12f, Cores.CINZA_ESCURO);
                g.rect(x + 1f, base + 6f, 22f, 2f, Cores.CINZA);
                g.rect(x + 16f, base + 8f, 6f, 6f, Cores.CORR_AZUL);
                g.rect(x + 18f, base + 10f, 2f, 2f, Cores.BRANCO);
            }
        }
    }
}