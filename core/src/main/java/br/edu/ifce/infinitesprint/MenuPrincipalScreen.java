package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class MenuPrincipalScreen extends BaseScreen {
    private final CenarioCorredor fundo = new CenarioCorredor();
    private final Rectangle botao = new Rectangle(178f, 88f, 100f, 26f);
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
        if (Teclado.confirmar()) {
            transicao(() -> jogo.irPara(new SelecaoSalaScreen(jogo)));
        }
    }

    @Override
    protected void desenhar() {
        fundo.desenharFundo(gfx, t * 40f);

        gfx.rect(48f, 128f, 360f, 82f, Cores.PRETO, 0.65f);
        gfx.borda(48f, 128f, 360f, 82f, 2f, Cores.OURO);
        gfx.textoCentro("INFINITE SPRINT", 228f, 200f, Gfx.TXT_GG, Cores.OURO);
        gfx.textoCentro("Escape do professor e abra o portão!", 228f, 156f, Gfx.TXT, Cores.BRANCO);

        Color borda = ((int) (t * 4f)) % 2 == 0 ? Cores.OURO : Cores.OURO_CLARO;
        gfx.rect(botao.x, botao.y, botao.width, botao.height, Cores.CORR_AZUL);
        gfx.borda(botao.x, botao.y, botao.width, botao.height, 2f, borda);
        gfx.textoCentro("JOGAR", botao.x + botao.width / 2f, botao.y + 20f, Gfx.TXT_M, Cores.BRANCO);
        gfx.textoCentro("ENTER ou clique para jogar", 228f, 40f, Gfx.TXT, Cores.CINZA_CLARO);

        Sprites.professorCorrendo(gfx, 0, 60f, CenarioCorredor.CHAO, t);
        Sprites.alunoLateral(gfx, jogo.personagem, 120f, CenarioCorredor.CHAO, Sprites.Pose.CORRENDO, t);
    }
}