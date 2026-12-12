package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class PauseMenu {
    public enum Acao { NENHUMA, CONTINUAR, MENU }

    private static final String[] ITENS = {"CONTINUAR", "VOLTAR AO MENU PRINCIPAL"};

    private final Rectangle[] botoes = {
            new Rectangle(118f, 116f, 220f, 26f),
            new Rectangle(118f, 84f, 220f, 26f)
    };
    private boolean aberto;
    private int selecionado;

    public boolean isAberto() { return aberto; }

    public void alternar() {
        aberto = !aberto;
        selecionado = 0;
    }

    public void fechar() { aberto = false; }

    public Acao atualizar(Gfx g) {
        if (Teclado.cima()) selecionado = (selecionado + ITENS.length - 1) % ITENS.length;
        if (Teclado.baixo()) selecionado = (selecionado + 1) % ITENS.length;

        if (Teclado.confirmar()) return acaoDe(selecionado);
        return Acao.NENHUMA;
    }

    private Acao acaoDe(int i) {
        return i == 0 ? Acao.CONTINUAR : Acao.MENU;
    }

    public void desenhar(Gfx g) {
        g.rect(0, 0, Gfx.LARGURA, Gfx.ALTURA, Cores.PRETO, 0.65f);
        g.rect(108f, 62f, 240f, 132f, Cores.CINZA_ESCURO);
        g.borda(108f, 62f, 240f, 132f, 2f, Cores.CINZA_CLARO);
        g.textoCentro("PAUSA", 228f, 186f, Gfx.TXT_G, Cores.OURO);
        for (int i = 0; i < botoes.length; i++) {
            Rectangle b = botoes[i];
            boolean sel = i == selecionado;
            g.rect(b.x, b.y, b.width, b.height, sel ? Cores.CORR_AZUL : Cores.PRETO, sel ? 0.95f : 0.5f);
            g.borda(b.x, b.y, b.width, b.height, 2f, sel ? Cores.OURO : Cores.CINZA);
            g.textoCentro(ITENS[i], b.x + b.width / 2f, b.y + 19f, Gfx.TXT, Cores.BRANCO);
        }
    }
}