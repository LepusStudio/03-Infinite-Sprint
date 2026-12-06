package br.edu.ifce.infinitesprint;

public interface Cenario {

    void desenharFundo(Gfx g, float distancia);

    void desenharObstaculo(Gfx g, Obstaculo o, float sx);
}