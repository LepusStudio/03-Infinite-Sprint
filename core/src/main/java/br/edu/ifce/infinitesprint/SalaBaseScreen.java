package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;

public abstract class SalaBaseScreen extends BaseScreen {
    protected static final float LADO = 256f;
    protected static final float OX = (Gfx.LARGURA - LADO) / 2f;

    protected static final float[] COL_X = {16f, 80f, 144f, 208f};
    protected static final float[] LIN_Y = {96f, 144f, 192f};
    protected static final float UN_LARGURA = 32f;

    protected final Jogador jogador;
    protected final Rectangle limites = new Rectangle(OX + 6f, 2f, 244f, 172f);
    protected final List<Rectangle> solidos = new ArrayList<>();
    protected float tempoSala;

    protected SalaBaseScreen(Main jogo, float ax, float ay) {
        super(jogo);
        this.jogador = new Jogador(wx(ax), wy(ay));
    }

    protected static float wx(float ax) { return OX + ax; }

    protected static float wy(float ay) { return LADO - ay; }

    protected static Rectangle rectArte(float ax, float ay, float w, float h) {
        return new Rectangle(OX + ax, LADO - (ay + h), w, h);
    }

    protected void adicionarUnidade(float ux, float uy, boolean cadeiraSolida) {
        solidos.add(rectArte(ux, uy, UN_LARGURA, 20f));
        if (cadeiraSolida) {
            solidos.add(rectArte(ux + 3f, uy + 17f, 26f, 22f));
        }
    }

    protected void desenharSala(Texture sala) {
        gfx.desenhar(sala, OX, 0f);
    }

    protected void desenharEstudante(int idx, float ux, float uy) {
        Personagem[] outros = outrosAlunos();
        Sprites.alunoSentado(gfx, outros[idx % outros.length], wx(ux + 16f), wy(uy + 36f));
    }

    private Personagem[] outrosAlunos() {
        List<Personagem> l = new ArrayList<>();
        for (Personagem p : Personagem.values()) {
            if (p != jogo.personagem && gfx.assets.temLinha2(p)) l.add(p);
        }
        if (l.isEmpty()) l.add(jogo.personagem);
        return l.toArray(new Personagem[0]);
    }

    protected void desenharSeta(float ax, float ay) {
        float b = MathUtils.sin(tempoSala * 5f) * 2f;
        float x = Math.round(wx(ax));
        float y = Math.round(wy(ay) + b);
        gfx.rect(x - 3f, y + 4f, 7f, 2f, Cores.OURO);
        gfx.rect(x - 2f, y + 2f, 5f, 2f, Cores.OURO);
        gfx.rect(x - 1f, y, 3f, 2f, Cores.OURO);
        gfx.rect(x - 1f, y + 6f, 3f, 3f, Cores.OURO_ESCURO);
    }

    protected void moverJogador(float dt, boolean livre) {
        jogador.atualizar(dt, livre, limites, solidos);
    }

    protected void desenharAviso(String texto) {
        float larg = gfx.larguraTexto(texto, Gfx.TXT) + 12f;
        float x = Math.max(4f, Math.min(Gfx.LARGURA - larg - 4f, jogador.getX() - larg / 2f));
        float y = jogador.getY() + 38f;
        gfx.rect(x, y, larg, 14f, Cores.PRETO, 0.9f);
        gfx.borda(x, y, larg, 14f, 1f, Cores.OURO);
        gfx.texto(texto, x + 6f, y + 11f, Gfx.TXT, Cores.BRANCO);
    }
}
