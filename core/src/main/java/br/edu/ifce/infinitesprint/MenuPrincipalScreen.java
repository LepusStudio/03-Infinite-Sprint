package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class MenuPrincipalScreen extends BaseScreen {
    private final Rectangle botao = new Rectangle(240f, 110f, 160f, 46f);
    private float t;

    public MenuPrincipalScreen(Main jogo) {
        super(jogo);
    }

    @Override
    protected boolean pausavel() {
        return false;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (emTransicao()) {
            return;
        }
        Vector2 m = gfx.mouse();
        boolean clique = Gdx.input.justTouched() && botao.contains(m.x, m.y);
        if (Teclado.confirmar() || clique) {
            transicao(() -> jogo.irPara(new SelecaoSalaScreen(jogo)));
        }
    }

    @Override
    protected void desenhar() {
        for (int ty = 0; ty < 12; ty++) {
            for (int tx = 0; tx < 20; tx++) {
                gfx.rect(tx * 32f, ty * 32f, 32f, 32f, ((tx + ty) & 1) == 0 ? Cores.PISO_PROG_A : Cores.PISO_PROG_B);
            }
        }
        gfx.rect(0f, 0f, Gfx.LARGURA, Gfx.ALTURA, Cores.PRETO, 0.35f);

        gfx.rect(60f, 240f, 520f, 90f, Cores.PRETO, 0.6f);
        gfx.borda(60f, 240f, 520f, 90f, 3f, Cores.OURO);
        gfx.textoCentro("INFINITE SPRINT", 320f, 316f, 3.6f, Cores.OURO);
        gfx.textoCentro("Escape do professor e abra o portão!", 320f, 262f, 1.1f, Cores.BRANCO);

        Color borda = ((int) (t * 4f)) % 2 == 0 ? Cores.OURO : Cores.OURO_CLARO;
        gfx.rect(botao.x, botao.y, botao.width, botao.height, Cores.AZUL);
        gfx.borda(botao.x, botao.y, botao.width, botao.height, 3f, borda);
        gfx.textoCentro("JOGAR", botao.x + botao.width / 2f, botao.y + 34f, 1.8f, Cores.BRANCO);
        gfx.textoCentro("ENTER ou clique para jogar", 320f, 92f, 0.85f, Cores.CINZA_CLARO);

        float sx = (t * 110f) % 760f - 60f;
        Sprites.professorLateral(gfx, sx - 80f, 22f, 0, t);
        Sprites.alunoLateral(gfx, sx, 22f, Sprites.Pose.CORRENDO, t);
    }
}