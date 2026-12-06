package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Screen;

public class CorridaScreen extends CorridaBaseScreen {
    public CorridaScreen(Main jogo, int tipoProfessor) {
        super(jogo, new CenarioCorredor(), tipoProfessor, "CORREDOR DA ESCOLA");
    }

    @Override
    protected Screen criarProximaTela(float distanciaFinal) {
        return new FlorestaScreen(jogo, tipoProfessor);
    }
}