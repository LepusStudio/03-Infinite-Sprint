package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

class BotaoPixel extends Actor implements Focavel {

    private final Runnable acao;
    private boolean foco;

    @Override public void focar(boolean f) { foco = f; }
    @Override public void ativar() { acao.run(); }

    private final Pintor pintor;
    private final int x, topo, w, h;
    private final Clicavel clique;
    private String rotulo;
    private Color base;

    BotaoPixel(Sessao jogo, String rotulo, Color base, int x, int topo, int w, int h, Runnable acao) {
        this.pintor = jogo.pintor;
        this.acao = acao;
        this.rotulo = rotulo;
        this.base = base;
        this.x = x;
        this.topo = topo;
        this.w = w;
        this.h = h;
        setBounds(x, Pintor.y(topo, h), w, h);
        clique = new Clicavel(acao);
        addListener(clique);
    }

    void setRotulo(String r) { this.rotulo = r; }
    void setBase(Color c) { this.base = c; }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        boolean press = clique.isVisualPressed();
        int dy = press ? 3 : 0;
        Color c = foco ? PixelFonte.clarear(base, 0.18f) : base;

        pintor.ret(batch, Sessao.COR_BORDA_ESCURA, x + 3, topo, w - 6, h);
        if (foco) pintor.ret(batch, Sessao.COR_OURO, x - 4, topo - 4, w + 8, h + 8);
        pintor.ret(batch, Sessao.COR_BORDA_ESCURA, x, topo + 3, w, h - 6);
        pintor.ret(batch, PixelFonte.escurecer(c, 0.35f), x + 3, topo + 3, w - 6, h - 6);
        pintor.ret(batch, c, x + 3, topo + 3 + dy, w - 6, h - 9 - dy);
        pintor.ret(batch, PixelFonte.clarear(c, 0.45f), x + 3, topo + 3 + dy, w - 6, 3);

        int esc = 2;
        while (esc > 1 && PixelFonte.largura(rotulo, esc) + 4 > w - 12) esc--;
        int areaTopo = 3 + dy, areaAlt = h - 9 - dy;
        int yLetra = areaTopo + (areaAlt - 7 * esc) / 2;
        PixelFonte.desenharCentrado(pintor, batch, rotulo, x + w / 2, topo + yLetra - PixelFonte.TOPO * esc,
                esc, Sessao.COR_CREME, Sessao.COR_CONTORNO);
    }
}