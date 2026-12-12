package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;

public class VitoriaScreen extends BaseScreen {
    private static final Color[] CONFETES = {Cores.VERMELHO, Cores.AMARELO, Cores.VERDE, Cores.CORR_AZUL, Cores.ROXO};

    private final CenarioFloresta fundo = new CenarioFloresta();
    private final int totalMoedas;
    private final int pontuacao;
    private final int recorde;
    private final boolean salvou;
    private float t;

    public VitoriaScreen(Main jogo) {
        super(jogo);
        this.totalMoedas = jogo.moedas.getTotal();
        this.pontuacao = jogo.sessao.calcularPontuacao(totalMoedas);
        this.salvou = jogo.sessao.salvarPartidaVencida();
        this.recorde = salvou ? jogo.sessao.getRecorde() : pontuacao;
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
        fundo.desenharFundo(gfx, t * 12f);

        gfx.textoCentro("VOCÊ VENCEU!", 228f, 250f, Gfx.TXT_GG, Cores.OURO);

        gfx.rect(48f, 146f, 360f, 66f, Cores.PRETO, 0.6f);
        gfx.borda(48f, 146f, 360f, 66f, 2f, Cores.OURO);
        Moeda.desenharIcone(gfx, 120f, 188f, t);
        gfx.textoCentro("Moedas coletadas: " + totalMoedas, 236f, 204f, Gfx.TXT_M, Cores.OURO_CLARO);
        gfx.textoCentro("Pontuação: " + pontuacao + "     Recorde: " + recorde, 228f, 186f, Gfx.TXT_M, Cores.BRANCO);
        gfx.textoQuebrado("Você escapou do professor, atravessou a floresta e abriu o portão. "
                + "Sua aventura chegou ao fim!", 60f, 168f, 336f, Gfx.TXT, Cores.CINZA_CLARO);

        Sprites.alunoLateral(gfx, jogo.personagem, 228f, CenarioFloresta.CHAO, Sprites.Pose.COMEMORANDO, t, 2f);

        for (int i = 0; i < 80; i++) {
            float x = (i * 97) % 456;
            float y = 256f - ((t * (30f + (i % 5) * 8f) + i * 23f) % 270f);
            gfx.rect(x + (i % 7), y, 3f, 3f, CONFETES[i % CONFETES.length]);
        }

        if (t > 1f && ((int) (t * 2f)) % 2 == 0) {
            gfx.textoCentro("ENTER: voltar ao menu principal", 228f, 34f, Gfx.TXT, Cores.BRANCO);
        }
    }
}