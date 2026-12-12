package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class SelecaoSalaScreen extends BaseScreen {
    private static final float PORTA_Y = 72f;
    private static final float PORTA_W = 60f;
    private static final float PORTA_H = 96f;

    private final float[] portaX = {96f, 300f};
    private final Rectangle[] areas = {
            new Rectangle(96f, PORTA_Y, PORTA_W, PORTA_H),
            new Rectangle(300f, PORTA_Y, PORTA_W, PORTA_H)
    };

    private int selecionada = -1;
    private boolean entrando;
    private float t;
    private float px = 228f;
    private float py = 52f;
    private Jogador.Direcao dir = Jogador.Direcao.CIMA;

    public SelecaoSalaScreen(Main jogo) {
        super(jogo);
    }

    @Override
    protected boolean pausavel() {
        return false;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (!entrando) {
            if (t < 0.4f) return;
            if (Teclado.esquerda()) selecionada = 0;
            if (Teclado.direita()) selecionada = 1;

            if (selecionada >= 0 && Teclado.confirmar()) entrando = true;
            return;
        }

        float alvoX = portaX[selecionada] + PORTA_W / 2f;
        if (Math.abs(px - alvoX) > 1.5f) {
            px += Math.signum(alvoX - px) * 80f * dt;
            dir = alvoX > px ? Jogador.Direcao.DIREITA : Jogador.Direcao.ESQUERDA;
        } else if (py < PORTA_Y - 2f) {
            py += 36f * dt;
            dir = Jogador.Direcao.CIMA;
        } else if (!emTransicao()) {
            final int escolha = selecionada;
            transicao(() -> jogo.irPara(escolha == 0 ? new SalaAulaScreen(jogo) : new SalaProgramacaoScreen(jogo)));
        }
    }

    @Override
    protected void desenhar() {
        gfx.rect(0f, PORTA_Y, Gfx.LARGURA, 144f, Cores.CORR_CREME);
        gfx.rect(0f, PORTA_Y, Gfx.LARGURA, 28f, Cores.CORR_VERMELHO);
        gfx.rect(0f, 200f, Gfx.LARGURA, 16f, Cores.CORR_PAREDE_ALTA);
        for (int ty = 0; ty < 3; ty++) {
            for (int tx = 0; tx < 58; tx++) {
                gfx.rect(tx * 8f, 48f + ty * 8f, 8f, 8f, ((tx + ty) & 1) == 0 ? Cores.CORR_MARROM : Cores.CORR_CREME);
            }
        }

        gfx.textoCentro("ESCOLHA UMA PORTA", 228f, 250f, Gfx.TXT_G, Cores.BRANCO);

        desenharPorta(0, "PORTA 1", "SALA DE FÍSICA", "Professora Jessyca");
        desenharPorta(1, "PORTA 2", "SALA DE PROGRAMAÇÃO", "Professor Roger");

        Sprites.alunoTopDown(gfx, jogo.personagem, px, py, dir, entrando, t);
    }

    private void desenharPorta(int i, String placa, String nome, String descricao) {
        float x = portaX[i];
        boolean sel = i == selecionada;

        gfx.rect(x - 3f, PORTA_Y, PORTA_W + 6f, PORTA_H + 3f, Cores.CORR_PORTA_BORDA);
        float abertura = sel ? 14f : 0f;
        float w = PORTA_W - abertura;
        gfx.rect(x, PORTA_Y, PORTA_W, PORTA_H, sel ? Cores.OURO_CLARO : Cores.PRETO);
        gfx.rect(x, PORTA_Y, w, PORTA_H, Cores.CORR_PORTA);
        gfx.borda(x, PORTA_Y, w, PORTA_H, 2f, Cores.CORR_VERMELHO);
        gfx.rect(x + w - 10f, PORTA_Y + 46f, 5f, 3f, Cores.CINZA_ESCURO);

        if (sel) {
            Color c = ((int) (t * 5f)) % 2 == 0 ? Cores.OURO : Cores.OURO_CLARO;
            float pulso = 0.5f + 0.5f * MathUtils.sin(t * 6f);
            gfx.rect(x - 8f, PORTA_Y - 3f, PORTA_W + 16f, PORTA_H + 20f, Cores.OURO, 0.10f + 0.15f * pulso);
            gfx.borda(x - 6f, PORTA_Y - 2f, PORTA_W + 12f, PORTA_H + 14f, 2f, c);
        }

        gfx.rect(x, 180f, PORTA_W, 12f, Cores.CINZA_ESCURO);
        gfx.textoCentro(placa, x + PORTA_W / 2f, 190f, Gfx.TXT, Cores.BRANCO);
        gfx.textoCentro(nome, x + PORTA_W / 2f, 40f, Gfx.TXT, sel ? Cores.OURO : Cores.BRANCO);
        gfx.textoCentro(descricao, x + PORTA_W / 2f, 26f, Gfx.TXT, Cores.CINZA_CLARO);
    }
}
