package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

abstract class TelaBase extends ScreenAdapter {

    private static final int QUADROS = 53, COLUNAS = 8;
    private static final int LARG_QUADRO = 240, ALT_QUADRO = 144;
    private static final int LARG_BORRADO = 80, ALT_BORRADO = 50;

    protected final Sessao jogo;
    protected final Stage stage;

    private final Array<Rectangle> vidros = new Array<>();
    private final TextureRegion quadro, borrado;
    private final Texture degrade;

    TelaBase(Sessao jogo) {
        this.jogo = jogo;
        this.stage = new Stage(new FitViewport(Sessao.LARGURA, Sessao.ALTURA), jogo.batch);
        stage.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
            @Override
            public boolean keyDown(com.badlogic.gdx.scenes.scene2d.InputEvent e, int k) {
                if (e.isHandled() || stage.getKeyboardFocus() instanceof com.badlogic.gdx.scenes.scene2d.ui.TextField) {
                    return false;
                }
                if (k == Keys.W || k == Keys.A || k == Keys.UP || k == Keys.LEFT) mover(-1);
                else if (k == Keys.S || k == Keys.D || k == Keys.DOWN || k == Keys.RIGHT) mover(1);
                else if (k == Keys.ENTER || k == Keys.SPACE) {
                    Array<Focavel> l = focaveis();
                    if (l.size > 0) l.get(foco % l.size).ativar();
                } else return false;
                return true;
            }
        });
        this.quadro = new TextureRegion(jogo.fundo);
        this.borrado = new TextureRegion(jogo.fundoBorrado);

        Pixmap p = new Pixmap(1, 256, Pixmap.Format.RGBA8888);
        p.setBlending(Pixmap.Blending.None);
        for (int i = 0; i < 256; i++) {
            p.setColor(10 / 255f, 5 / 255f, 20 / 255f, (70 + 80 * i / 255f) / 255f);
            p.drawPixel(0, i);
        }
        degrade = new Texture(p);
        p.dispose();
    }

    private int foco;

    private Array<Focavel> focaveis() {
        Array<Focavel> l = new Array<>();
        for (com.badlogic.gdx.scenes.scene2d.Actor a : stage.getActors()) {
            if (a instanceof Focavel) l.add((Focavel) a);
        }
        return l;
    }

    private void mover(int passo) {
        Array<Focavel> l = focaveis();
        if (l.size == 0) return;
        foco = (foco + passo + l.size) % l.size;
        for (int i = 0; i < l.size; i++) l.get(i).focar(i == foco);
    }

    protected void vidro(int x, int y, int w, int h) {
        vidros.add(new Rectangle(x, y, w, h));
    }

    @Override
    public void show() {
        // so o teclado chega ao stage: o mouse e ignorado
        Gdx.input.setInputProcessor(new com.badlogic.gdx.InputAdapter() {
            @Override public boolean keyDown(int k) { return stage.keyDown(k); }
            @Override public boolean keyUp(int k) { return stage.keyUp(k); }
            @Override public boolean keyTyped(char c) { return stage.keyTyped(c); }
        });
        foco = 0;
        mover(0);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        stage.getViewport().apply();
        SpriteBatch batch = jogo.batch;
        batch.setProjectionMatrix(stage.getCamera().combined);
        batch.begin();
        desenharFundo(batch);
        batch.end();
        stage.act(delta);
        stage.draw();
    }

    private void desenharFundo(SpriteBatch batch) {
        int i = (int) ((TimeUtils.millis() / 100) % QUADROS);
        int col = i % COLUNAS, lin = i / COLUNAS;

        float s = Math.max((float) Sessao.LARGURA / LARG_QUADRO, (float) Sessao.ALTURA / ALT_QUADRO);
        float w = LARG_QUADRO * s, h = ALT_QUADRO * s;
        quadro.setRegion(col * (LARG_QUADRO + 2) + 1, lin * (ALT_QUADRO + 2) + 1, LARG_QUADRO, ALT_QUADRO);
        batch.draw(quadro, (Sessao.LARGURA - w) / 2, (Sessao.ALTURA - h) / 2, w, h);

        float tw = jogo.fundoBorrado.getWidth(), th = jogo.fundoBorrado.getHeight();
        float x0 = col * (LARG_BORRADO + 2) + 1, y0 = lin * (ALT_BORRADO + 2) + 1;
        for (Rectangle r : vidros) {
            float u0 = (r.x + (w - Sessao.LARGURA) / 2f) / w;
            float v0 = (r.y + (h - Sessao.ALTURA) / 2f) / h;
            float u1 = u0 + r.width / w;
            float v1 = v0 + r.height / h;
            borrado.setRegion((x0 + 0.5f + u0 * (LARG_BORRADO - 1)) / tw,
                    (y0 + 0.5f + v0 * (ALT_BORRADO - 1)) / th,
                    (x0 + 0.5f + u1 * (LARG_BORRADO - 1)) / tw,
                    (y0 + 0.5f + v1 * (ALT_BORRADO - 1)) / th);
            batch.draw(borrado, r.x, Pintor.y(r.y, r.height), r.width, r.height);
        }

        batch.draw(degrade, 0, 0, Sessao.LARGURA, Sessao.ALTURA);

        Pintor p = jogo.pintor;
        Color escuro = Sessao.rgba(22, 12, 34, 125);
        Color reflexo = Sessao.rgba(255, 255, 255, 22);
        Color borda = Sessao.rgba(255, 255, 255, 170);
        Color contorno = Sessao.rgba(0, 0, 0, 90);
        for (Rectangle r : vidros) {
            p.ret(batch, escuro, r.x, r.y, r.width, r.height);
            p.ret(batch, reflexo, r.x, r.y, r.width, r.height / 3);
            p.moldura(batch, borda, r.x, r.y, r.width, r.height, 2);
            p.moldura(batch, contorno, r.x - 1, r.y - 1, r.width + 2, r.height + 2, 1);
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        degrade.dispose();
    }
}