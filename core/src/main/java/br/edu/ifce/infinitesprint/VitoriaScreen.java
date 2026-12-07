package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;

public class VitoriaScreen extends BaseScreen {
    private static final Color[] CONFETES = {Cores.VERMELHO, Cores.AMARELO, Cores.VERDE, Cores.AZUL, Cores.ROXO};

    private final int totalMoedas;
    private float t;

    public VitoriaScreen(Main jogo) {
        super(jogo);
        this.totalMoedas = jogo.moedas.getTotal();
    }

    @Override
    protected boolean pausavel() {
        return false;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (t > 1f && Teclado.confirmar() && !emTransicao()) {
            transicao(jogo::irParaMenu);
        }
    }

    @Override
    protected void desenhar() {
        gfx.rect(0f, 0f, Gfx.LARGURA, Gfx.ALTURA, Cores.CEU_ALTO);
        gfx.rect(0f, 0f, Gfx.LARGURA, 90f, Cores.GRAMA);
        gfx.rect(0f, 84f, Gfx.LARGURA, 6f, Cores.GRAMA_CLARA);

        // confete caindo
        for (int i = 0; i < 90; i++) {
            float x = (i * 97) % 640;
            float y = 360f - ((t * (50f + (i % 5) * 12f) + i * 37f) % 380f);
            gfx.rect(x + (i % 7), y, 5f, 5f, CONFETES[i % CONFETES.length]);
        }

        gfx.rect(70f, 190f, 500f, 150f, Cores.PRETO, 0.55f);
        gfx.borda(70f, 190f, 500f, 150f, 3f, Cores.OURO);
        gfx.textoCentro("VOCÊ VENCEU!", 320f, 330f, 4f, Cores.OURO);
        Moeda.desenharIcone(gfx, 214f, 252f, t);
        gfx.textoCentro("Moedas coletadas: " + totalMoedas, 330f, 268f, 1.7f, Cores.OURO_CLARO);
        gfx.textoQuebrado("Você escapou do professor, atravessou a floresta e abriu o portão. "
                + "Sua aventura chegou ao fim!", 100f, 232f, 440f, 1.05f, Cores.BRANCO);

        Sprites.alunoLateral(gfx, 320f, 90f, Sprites.Pose.COMEMORANDO, t);
        Sprites.alunoLateral(gfx, 230f, 90f, Sprites.Pose.COMEMORANDO, t + 0.4f);
        Sprites.alunoLateral(gfx, 410f, 90f, Sprites.Pose.COMEMORANDO, t + 0.8f);

        if (t > 1f && ((int) (t * 2f)) % 2 == 0) {
            gfx.textoCentro("ENTER: voltar ao menu principal", 320f, 40f, 1f, Cores.BRANCO);
        }
    }
}