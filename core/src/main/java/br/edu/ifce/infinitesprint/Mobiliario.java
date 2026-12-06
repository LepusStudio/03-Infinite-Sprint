package br.edu.ifce.infinitesprint;

public final class Mobiliario {
    private Mobiliario() {}

    public static void mesa(Gfx g, float x, float y, float w) {
        g.rect(x, y, w, 22f, Cores.MADEIRA_ESCURA);
        g.rect(x, y + 5f, w, 17f, Cores.MADEIRA_CLARA);
        g.rect(x + 2f, y + 19f, w - 4f, 2f, Cores.BRANCO, 0.25f);
    }

    public static void cadeira(Gfx g, float x, float y, boolean destaque) {
        g.rect(x, y, 20f, 10f, destaque ? Cores.VERDE : Cores.CADEIRA);
        g.rect(x + 2f, y + 10f, 16f, 6f, destaque ? Cores.GRAMA_ESCURA : Cores.CADEIRA_ESCURA);
        if (destaque) {
            g.borda(x - 2f, y - 2f, 24f, 20f, 2f, Cores.OURO);
        }
    }

    public static void computador(Gfx g, float x, float y, float t, boolean erro) {
        g.rect(x + 9f, y - 3f, 10f, 4f, Cores.CINZA_ESCURO);
        g.rect(x, y, 28f, 22f, Cores.CINZA_ESCURO);
        boolean vermelho = erro && ((int) (t * 3f)) % 2 == 0;
        g.rect(x + 2f, y + 3f, 24f, 17f, vermelho ? Cores.VERMELHO : Cores.TELA_AZUL);
        g.rect(x + 4f, y + 15f, 10f, 2f, Cores.BRANCO, 0.8f);
        g.rect(x + 4f, y + 11f, 16f, 2f, Cores.BRANCO, 0.5f);
        g.rect(x + 4f, y + 7f, 12f, 2f, Cores.BRANCO, 0.5f);
    }
}