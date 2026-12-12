package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.TimeUtils;

public class Main extends Game {
    public Gfx gfx;
    public Sessao sessao;
    public final SistemaMoedas moedas = new SistemaMoedas();
    public final GerenciadorPergunta perguntas = new GerenciadorPergunta();

    public Personagem personagem = Personagem.ALUNA1;

    public long inicioPartidaMs;
    public float distanciaPx;
    public int colisoes;

    @Override
    public void create() {
        com.badlogic.gdx.Gdx.input.setCursorCatched(true);
        gfx = new Gfx();
        sessao = new Sessao(this);
        setScreen(sessao.telaLogin);
    }

    public void novaPartida() {
        sessao.reiniciarMusica();
        moedas.zerar();
        colisoes = 0;
        distanciaPx = 0f;
        inicioPartidaMs = TimeUtils.millis();
    }

    public void irPara(Screen nova) {
        Screen anterior = getScreen();
        setScreen(nova);
        if (anterior != null && !(anterior instanceof TelaBase)) {
            anterior.dispose();
        }
    }

    public void irParaMenu() {
        sessao.reiniciarMusica();
        moedas.zerar();
        colisoes = 0;
        distanciaPx = 0f;
        irPara(sessao.telaMenu);
    }

    @Override
    public void dispose() {
        Screen atual = getScreen();
        super.dispose();
        if (atual != null && !(atual instanceof TelaBase)) {
            atual.dispose();
        }
        if (sessao != null) {
            sessao.dispose();
        }
        if (gfx != null) {
            gfx.dispose();
        }
    }
}