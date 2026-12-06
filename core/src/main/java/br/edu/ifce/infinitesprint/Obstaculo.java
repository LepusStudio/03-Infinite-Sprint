package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.Rectangle;

public class Obstaculo {
    public enum Tipo { PULAR, AGACHAR }

    private final Tipo tipo;
    private final int variante;
    private final Rectangle caixa;

    public Obstaculo(Tipo tipo, int variante, float x, float chao) {
        this.tipo = tipo;
        this.variante = variante;
        this.caixa = (tipo == Tipo.PULAR)
                ? new Rectangle(x, chao, 28f, 24f)
                : new Rectangle(x, chao + 22f, 44f, 40f);
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getVariante() {
        return variante;
    }

    public Rectangle getCaixa() {
        return caixa;
    }
}