package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.TimeUtils;

class CartaoPersonagem extends Actor implements Focavel {

    private final Runnable acao;

    private boolean foco;

    @Override public void focar(boolean f) { foco = f; }
    @Override public void ativar() { acao.run(); }

    private final Pintor pintor;
    private final TextureRegion sprite;
    private final int escala;
    private final String nome;
    private final int x, topo, w, h;
    private boolean selecionado;

    CartaoPersonagem(Sessao jogo, TextureRegion sprite, int escala, String nome, int x, int topo, int w, int h, Runnable acao) {
        this.pintor = jogo.pintor;
        this.acao = acao;
        this.sprite = sprite;
        this.escala = escala;
        this.nome = nome;
        this.x = x;
        this.topo = topo;
        this.w = w;
        this.h = h;
        setBounds(x, Pintor.y(topo, h), w, h);
        addListener(new Clicavel(acao));
    }

    void setSelecionado(boolean s) { this.selecionado = s; }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (foco) pintor.moldura(batch, Sessao.COR_CREME, x - 6, topo - 6, w + 12, h + 12, 3);
        if (selecionado) {
            pintor.ret(batch, Sessao.rgba(255, 205, 60, 55), x, topo, w, h);
            pintor.moldura(batch, Sessao.COR_OURO, x, topo, w, h, 5);
            pintor.moldura(batch, Sessao.COR_CONTORNO, x - 2, topo - 2, w + 4, h + 4, 2);
        }

        pintor.elipse(batch, new Color(0, 0, 0, (selecionado ? 70 : 50) / 255f), x + w / 2 - 38, topo + 170, 76, 12);

        int balanco = selecionado ? (int) Math.round(4 * Math.sin(TimeUtils.millis() / 180.0)) : 0;
        int sw = sprite.getRegionWidth() * escala;
        int sh = sprite.getRegionHeight() * escala;
        int sx = x + (w - sw) / 2;
        int sy = topo + 18 + (150 - sh) + (selecionado ? -4 : 0) + balanco;
        batch.draw(sprite, sx, Pintor.y(sy, sh), sw, sh);

        PixelFonte.desenharCentrado(pintor, batch, nome, x + w / 2, topo + h - 12 - PixelFonte.LINHAS * 3 + 14,
                3, selecionado ? Sessao.COR_OURO : Sessao.COR_CREME, Sessao.COR_CONTORNO);
    }
}