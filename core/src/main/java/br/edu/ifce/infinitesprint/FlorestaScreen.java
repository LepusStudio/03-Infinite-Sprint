package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Screen;

public class FlorestaScreen extends CorridaBaseScreen {
    public FlorestaScreen(Main jogo, int tipoProfessor) {
        super(jogo, new CenarioFloresta(), tipoProfessor, "FLORESTA");
    }

    @Override
    protected boolean terminaNoPortao() {
        return true;
    }

    @Override
    protected void desenharPortao(float sx) {
        CenarioFloresta.desenharPortao(gfx, sx, 0f);
    }

    @Override
    protected Screen criarProximaTela(float distanciaFinal) {
        return new PortaoFinalScreen(jogo, distanciaFinal);
    }
}