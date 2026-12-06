package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;

public abstract class SalaBaseScreen extends BaseScreen {
    protected static class ObjetoCena {
        final float y;
        final Runnable desenho;

        ObjetoCena(float y, Runnable desenho) {
            this.y = y;
            this.desenho = desenho;
        }
    }

    protected final Jogador jogador;
    protected final Rectangle limites = new Rectangle(20f, 8f, 600f, 232f);
    protected final List<Rectangle> solidos = new ArrayList<>();
    protected final List<ObjetoCena> objetos = new ArrayList<>();
    protected float tempoSala;

    protected SalaBaseScreen(Main jogo, float xInicial, float yInicial) {
        super(jogo);
        this.jogador = new Jogador(xInicial, yInicial);
    }

    protected void moverJogador(float dt, boolean livre) {
        jogador.atualizar(dt, livre, limites, solidos);
    }

    protected void desenharPiso(Color a, Color b) {
        for (int ty = 0; ty < 8; ty++) {
            for (int tx = 0; tx < 20; tx++) {
                gfx.rect(tx * 32f, ty * 32f, 32f, 32f, ((tx + ty) & 1) == 0 ? a : b);
            }
        }
    }

    protected void desenharParede(Color cor, Color rodape) {
        gfx.rect(0f, 250f, Gfx.LARGURA, 110f, cor);
        gfx.rect(0f, 250f, Gfx.LARGURA, 10f, rodape);
    }

    protected void desenharObjetosEJogador() {
        float jy = jogador.getY();
        for (ObjetoCena o : objetos) {
            if (o.y > jy) o.desenho.run();
        }
        jogador.desenhar(gfx);
        for (ObjetoCena o : objetos) {
            if (o.y <= jy) o.desenho.run();
        }
    }

    protected void desenharAviso(String texto) {
        float larg = gfx.larguraTexto(texto, 1f) + 20f;
        float x = Math.max(4f, Math.min(Gfx.LARGURA - larg - 4f, jogador.getX() - larg / 2f));
        float y = jogador.getY() + 36f;
        gfx.rect(x, y, larg, 24f, Cores.PRETO, 0.85f);
        gfx.borda(x, y, larg, 24f, 2f, Cores.OURO);
        gfx.texto(texto, x + 10f, y + 19f, 1f, Cores.BRANCO);
    }
}