package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.text.Normalizer;

public class Gfx implements Disposable {
    public static final float LARGURA = 456f;
    public static final float ALTURA = 256f;

    public static final float TXT = 2f / 3f;
    public static final float TXT_M = 1f;
    public static final float TXT_G = 4f / 3f;
    public static final float TXT_GG = 5f / 3f;

    public final OrthographicCamera camera = new OrthographicCamera();
    public final FitViewport viewport = new FitViewport(LARGURA, ALTURA, camera);
    public final SpriteBatch batch = new SpriteBatch();
    public final BitmapFont fonte = criarFonte();
    private float escalaFonte = 1f;
    public final Assets assets;

    private final Texture pixel;
    private final GlyphLayout layout = new GlyphLayout();
    private final Vector2 mouse = new Vector2();
    private final boolean fonteTemAcentos;

    private static final String FONTE_TTF = "VCR_OSD_MONO.ttf";

    private static BitmapFont criarFonte() {
        if (!Gdx.files.internal(FONTE_TTF).exists()) {
            Gdx.app.error("Fonte", "Coloque " + FONTE_TTF + " na pasta assets.");
            return new BitmapFont();
        }
        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator g =
                new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator(Gdx.files.internal(FONTE_TTF));
        com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter p =
                new com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter();
        p.size = 48;
        BitmapFont f = g.generateFont(p);
        f.setUseIntegerPositions(false);
        g.dispose();
        return f;
    }

    public Gfx() {
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(Color.WHITE);
        pm.fill();
        pixel = new Texture(pm);
        pm.dispose();
        fonte.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        if (Gdx.files.internal(FONTE_TTF).exists()) escalaFonte = 0.25f;
        fonteTemAcentos = fonte.getData().hasGlyph('\u00c3') && fonte.getData().hasGlyph('\u00ea')
                && fonte.getData().hasGlyph('\u00e7');
        assets = new Assets();
    }

    public void redimensionar(int largura, int altura) {
        viewport.update(largura, altura, true);
    }

    public void iniciarQuadro() {
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
    }

    public Vector2 mouse() {
        return viewport.unproject(mouse.set(Gdx.input.getX(), Gdx.input.getY()));
    }

    public void rect(float x, float y, float w, float h, Color c) {
        batch.setColor(c);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    public void rect(float x, float y, float w, float h, Color c, float alfa) {
        batch.setColor(c.r, c.g, c.b, alfa);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    public void borda(float x, float y, float w, float h, float e, Color c) {
        rect(x, y, w, e, c);
        rect(x, y + h - e, w, e, c);
        rect(x, y, e, h, c);
        rect(x + w - e, y, e, h, c);
    }

    public void repetirHorizontal(Texture t, float distancia, float y) {
        int largura = t.getWidth();
        int inicio = -Math.floorMod(Math.round(distancia), largura);
        for (int x = inicio; x < LARGURA; x += largura) {
            desenhar(t, x, y);
        }
    }

    public void desenhar(Texture t, float x, float y) {
        batch.draw(t, Math.round(x), Math.round(y));
    }

    public void desenhar(TextureRegion r, float x, float y, float w, float h, boolean espelhar) {
        float px = Math.round(x);
        float py = Math.round(y);
        if (espelhar) {
            batch.draw(r, px + w, py, -w, h);
        } else {
            batch.draw(r, px, py, w, h);
        }
    }

    public void desenhar(TextureRegion r, float x, float y, float w, float h, boolean espelhar, Color tint) {
        batch.setColor(tint);
        desenhar(r, x, y, w, h, espelhar);
        batch.setColor(Color.WHITE);
    }

    private String ajustar(String s) {
        if (fonteTemAcentos) {
            return s;
        }
        return Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }

    private void preparar(String texto, float escala, float largura, boolean quebrar) {
        String s = ajustar(texto);
        fonte.getData().setScale(escala * escalaFonte);
        if (quebrar) {
            layout.setText(fonte, s, Color.WHITE, largura, Align.left, true);
        } else {
            layout.setText(fonte, s, Color.WHITE, 0f, Align.left, false);
        }
    }

    private void desenharLayout(float x, float y, Color c) {
        float px = Math.round(x);
        float py = Math.round(y);
        // GlyphLayout stores its own colors; tint the cache after populating it.
        fonte.getCache().clear();
        fonte.getCache().addText(layout, px, py);
        fonte.getCache().tint(c);
        fonte.getCache().draw(batch);
    }

    public void texto(String s, float x, float y, float escala, Color c) {
        preparar(s, escala, 0f, false);
        desenharLayout(x, y, c);
    }

    public void textoCentro(String s, float cx, float y, float escala, Color c) {
        preparar(s, escala, 0f, false);
        desenharLayout(cx - layout.width / 2f, y, c);
    }

    public void textoQuebrado(String s, float x, float y, float largura, float escala, Color c) {
        preparar(s, escala, largura, true);
        desenharLayout(x, y, c);
    }

    public void textoAjustado(String s, float x, float y, float largura, float escala, Color c) {
        float medida = larguraTexto(s, escala);
        if (medida > largura) escala *= largura / medida;
        texto(s, x, y, escala, c);
    }

    public void textoQuebradoAjustado(String s, float x, float y, float largura, float altura, float escala, Color c) {
        preparar(s, escala, largura, true);
        while (layout.height > altura && escala > 0.35f) {
            escala *= 0.9f;
            preparar(s, escala, largura, true);
        }
        desenharLayout(x, y, c);
    }

    public float larguraTexto(String s, float escala) {
        preparar(s, escala, 0f, false);
        return layout.width;
    }

    @Override
    public void dispose() {
        batch.dispose();
        fonte.dispose();
        pixel.dispose();
        assets.dispose();
    }
}