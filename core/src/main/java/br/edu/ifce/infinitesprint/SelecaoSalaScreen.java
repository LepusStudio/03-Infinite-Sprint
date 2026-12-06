package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

/** Selecao das salas: duas portas. A/D ou mouse escolhem, ENTER ou clique confirmam. */
public class SelecaoSalaScreen extends BaseScreen {
    private static final float PORTA_Y = 100f;
    private static final float PORTA_W = 130f;
    private static final float PORTA_H = 170f;

    private final float[] portaX = {110f, 400f};
    private final Rectangle[] areas = {
            new Rectangle(110f, PORTA_Y, PORTA_W, PORTA_H),
            new Rectangle(400f, PORTA_Y, PORTA_W, PORTA_H)
    };

    private int selecionada;
    private boolean entrando;
    private float t;
    private float px = 320f;
    private float py = 26f;
    private Jogador.Direcao dir = Jogador.Direcao.CIMA;

    public SelecaoSalaScreen(Main jogo) {
        super(jogo);
    }

    @Override
    protected boolean pausavel() {
        return false;
    }

    private void confirmar() {
        entrando = true;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (!entrando) {
            if (Teclado.esquerda()) selecionada = 0;
            if (Teclado.direita()) selecionada = 1;

            Vector2 m = gfx.mouse();
            boolean moveu = Gdx.input.getDeltaX() != 0 || Gdx.input.getDeltaY() != 0;
            boolean clique = Gdx.input.justTouched();
            for (int i = 0; i < areas.length; i++) {
                if (areas[i].contains(m.x, m.y)) {
                    if (moveu || clique) selecionada = i;
                    if (clique) confirmar();
                }
            }
            if (Teclado.confirmar()) confirmar();
            return;
        }

        // o personagem anda ate a porta escolhida e "entra" nela
        float alvoX = portaX[selecionada] + PORTA_W / 2f;
        if (Math.abs(px - alvoX) > 2f) {
            px += Math.signum(alvoX - px) * 150f * dt;
            dir = alvoX > px ? Jogador.Direcao.DIREITA : Jogador.Direcao.ESQUERDA;
        } else if (py < PORTA_Y - 4f) {
            py += 70f * dt;
            dir = Jogador.Direcao.CIMA;
        } else if (!emTransicao()) {
            final int escolha = selecionada;
            transicao(() -> jogo.irPara(escolha == 0 ? new SalaAulaScreen(jogo) : new SalaProgramacaoScreen(jogo)));
        }
    }

    @Override
    protected void desenhar() {
        // piso do saguao (visto de cima) e parede
        for (int ty = 0; ty < 4; ty++) {
            for (int tx = 0; tx < 20; tx++) {
                gfx.rect(tx * 32f, ty * 32f, 32f, 32f, ((tx + ty) & 1) == 0 ? Cores.PISO_CLARO : Cores.PISO_ESCURO);
            }
        }
        gfx.rect(0f, 90f, Gfx.LARGURA, 270f, Cores.PAREDE_CORREDOR);
        gfx.rect(0f, 90f, Gfx.LARGURA, 8f, Cores.PAREDE_ESCURA);

        gfx.textoCentro("ESCOLHA UMA PORTA", 320f, 354f, 1.6f, Cores.CINZA_ESCURO);
        gfx.textoCentro("A / D: escolher    ENTER ou clique: entrar", 320f, 330f, 0.85f, Cores.CINZA_ESCURO);

        desenharPorta(0, "PORTA 1", "SALA DE FÍSICA", "Prof. de Física e Matemática");
        desenharPorta(1, "PORTA 2", "SALA DE PROGRAMAÇÃO", "Prof. de Informática e Programação");

        Sprites.alunoTopDown(gfx, px, py, dir, entrando, t);
    }

    private void desenharPorta(int i, String placa, String nome, String descricao) {
        float x = portaX[i];
        boolean sel = i == selecionada;
        Color cor = i == 0 ? Cores.AZUL : Cores.VERDE;
        Color escura = i == 0 ? Cores.ARMARIO_ESCURO : Cores.GRAMA_ESCURA;

        gfx.rect(x - 10f, PORTA_Y - 2f, PORTA_W + 20f, PORTA_H + 14f, Cores.MADEIRA_ESCURA);
        float abertura = sel ? 24f : 0f;
        float w = PORTA_W - abertura;
        gfx.rect(x, PORTA_Y, PORTA_W, PORTA_H, sel ? Cores.OURO_CLARO : Cores.PRETO);
        gfx.rect(x, PORTA_Y, w, PORTA_H, cor);
        gfx.rect(x + 12f, PORTA_Y + 12f, w - 24f, 62f, escura);
        gfx.rect(x + 12f, PORTA_Y + 90f, w - 24f, 62f, escura);
        gfx.rect(x + w - 16f, PORTA_Y + 80f, 6f, 6f, Cores.OURO);

        if (sel) {
            float pulso = 0.5f + 0.5f * MathUtils.sin(t * 6f);
            gfx.rect(x - 18f, PORTA_Y - 8f, PORTA_W + 36f, PORTA_H + 30f, Cores.OURO, 0.12f + 0.18f * pulso);
            gfx.borda(x - 14f, PORTA_Y - 6f, PORTA_W + 28f, PORTA_H + 26f, 3f,
                    ((int) (t * 5f)) % 2 == 0 ? Cores.OURO : Cores.OURO_CLARO);
        }

        gfx.rect(x, 292f, PORTA_W, 24f, Cores.CINZA_ESCURO);
        gfx.textoCentro(placa, x + PORTA_W / 2f, 310f, 1f, Cores.BRANCO);
        gfx.textoCentro(nome, x + PORTA_W / 2f, 86f, 0.95f, Cores.CINZA_ESCURO);
        gfx.textoCentro(descricao, x + PORTA_W / 2f, 66f, 0.75f, Cores.CINZA_ESCURO);
    }
}