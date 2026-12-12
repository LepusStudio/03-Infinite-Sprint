package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

class TelaLogin extends TelaBase {

    private final TextField campoNome;
    private final Texture caixa, cursor, selecao;

    TelaLogin(Sessao jogo) {
        super(jogo);
        vidro(170, 168, 300, 160);

        stage.addActor(new RotuloPixel(jogo, "BEM-VINDO AO", 3, Sessao.COR_CREME, 0, 18, Sessao.LARGURA));
        stage.addActor(new RotuloPixel(jogo, "INFINITE SPRINT!", 5, Sessao.COR_OURO, 0, 65, Sessao.LARGURA));
        stage.addActor(new RotuloPixel(jogo, "DIGITE O SEU NOME:", 2, Sessao.COR_CREME, 190, 176, 260, false));

        caixa = caixaDeTexto();
        cursor = cor(2, 20, Sessao.COR_CONTORNO);
        selecao = cor(1, 1, Sessao.rgba(0, 168, 150, 110));

        TextureRegionDrawable fundoCampo = new TextureRegionDrawable(new TextureRegion(caixa));
        fundoCampo.setLeftWidth(11);
        fundoCampo.setRightWidth(11);
        TextField.TextFieldStyle estilo = new TextField.TextFieldStyle(jogo.fonte, Sessao.rgb(50, 30, 30),
                new TextureRegionDrawable(new TextureRegion(cursor)),
                new TextureRegionDrawable(new TextureRegion(selecao)), fundoCampo);

        campoNome = new TextField("", estilo);
        campoNome.setMaxLength(20);
        campoNome.setBounds(190, Pintor.y(208, 38), 260, 38);
        campoNome.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                if (keycode == Input.Keys.ENTER || keycode == Input.Keys.NUMPAD_ENTER) {
                    entrar();
                    return true;
                }
                return false;
            }
        });
        stage.addActor(campoNome);

        stage.addActor(new BotaoPixel(jogo, "LOGIN", Sessao.COR_TURQUESA, 250, 262, 140, 42, this::entrar));
    }

    private void entrar() {
        String nome = campoNome.getText().trim();
        if (nome.isEmpty()) {
            Aviso.mostrar(jogo, stage, "AVISO", "Por favor, insira um nome!");
        } else {
            jogo.entrarJogador(nome);
            jogo.setScreen(jogo.telaPersonalizacao);
        }
    }

    @Override
    public void show() {
        super.show();
        stage.setKeyboardFocus(campoNome);
    }

    private static Texture cor(int w, int h, Color c) {
        Pixmap p = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        p.setColor(c);
        p.fill();
        Texture t = new Texture(p);
        p.dispose();
        return t;
    }

    private static Texture caixaDeTexto() {
        Pixmap p = new Pixmap(260, 38, Pixmap.Format.RGBA8888);
        p.setBlending(Pixmap.Blending.None);
        p.setColor(Sessao.COR_BORDA_ESCURA);
        p.fill();
        p.setColor(Sessao.rgba(255, 255, 255, 225));
        p.fillRectangle(3, 3, 254, 32);
        Texture t = new Texture(p);
        p.dispose();
        return t;
    }

    @Override
    public void dispose() {
        super.dispose();
        caixa.dispose();
        cursor.dispose();
        selecao.dispose();
    }
}