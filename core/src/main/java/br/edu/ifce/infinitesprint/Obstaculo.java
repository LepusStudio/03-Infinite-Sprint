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
                ? new Rectangle(x, chao, 16f, 14f)
                : new Rectangle(x, chao + 33f, 24f, 22f);
    }

    public Tipo getTipo() { return tipo; }
    public int getVariante() { return variante; }
    public Rectangle getCaixa() { return caixa; }
}