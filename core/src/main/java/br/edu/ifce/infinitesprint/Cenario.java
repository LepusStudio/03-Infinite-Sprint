package br.edu.ifce.infinitesprint;

public interface Cenario {
    float getChaoY();

    void desenharFundo(Gfx g, float distancia);

    void desenharObstaculo(Gfx g, Obstaculo o, float sx);
}