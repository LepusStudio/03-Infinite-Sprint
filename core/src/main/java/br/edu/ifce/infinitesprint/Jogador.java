package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.Rectangle;

import java.util.List;

public class Jogador {
    public enum Direcao { CIMA, BAIXO, ESQUERDA, DIREITA }

    private static final float VELOCIDADE = 95f;

    private float x;
    private float y;
    private Direcao direcao = Direcao.BAIXO;
    private boolean andando;
    private boolean sentado;
    private float tempo;
    private final Rectangle pes = new Rectangle();

    public Jogador(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void atualizar(float dt, boolean livre, Rectangle limites, List<Rectangle> solidos) {
        andando = false;
        if (!livre) {
            return;
        }
        float dx = 0f;
        float dy = 0f;
        if (Teclado.esquerdaPressionada()) dx -= 1f;
        if (Teclado.direitaPressionada()) dx += 1f;
        if (Teclado.baixoPressionada()) dy -= 1f;
        if (Teclado.cimaPressionada()) dy += 1f;
        if (dx == 0f && dy == 0f) {
            return;
        }
        andando = true;
        tempo += dt;
        if (dx != 0f && dy != 0f) {
            dx *= 0.7071f;
            dy *= 0.7071f;
        }
        if (dx < 0f) direcao = Direcao.ESQUERDA;
        else if (dx > 0f) direcao = Direcao.DIREITA;
        else if (dy > 0f) direcao = Direcao.CIMA;
        else direcao = Direcao.BAIXO;

        tentarMover(dx * VELOCIDADE * dt, 0f, limites, solidos);
        tentarMover(0f, dy * VELOCIDADE * dt, limites, solidos);
    }

    private void tentarMover(float mx, float my, Rectangle limites, List<Rectangle> solidos) {
        float nx = x + mx;
        float ny = y + my;
        pes.set(nx - 6f, ny, 12f, 8f);
        if (!limites.contains(pes)) {
            return;
        }
        for (Rectangle s : solidos) {
            if (s.overlaps(pes)) {
                return;
            }
        }
        x = nx;
        y = ny;
    }

    public void desenhar(Gfx g) {
        if (sentado) {
            Sprites.alunoDeCostas(g, x, y + 4f, Cores.AZUL, Cores.CABELO_ESCURO);
        } else {
            Sprites.alunoTopDown(g, x, y, direcao, andando, tempo);
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setPosicao(float x, float y) { this.x = x; this.y = y; }
    public void setDirecao(Direcao d) { this.direcao = d; }
    public boolean isSentado() { return sentado; }
    public void setSentado(boolean sentado) { this.sentado = sentado; }
}