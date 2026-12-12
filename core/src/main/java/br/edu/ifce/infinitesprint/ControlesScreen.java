package br.edu.ifce.infinitesprint;

public class ControlesScreen extends BaseScreen {
    private static final String[] LINHAS = {
        "W A S D: andar", "W: pular na corrida", "S: agachar na corrida",
        "D: correr mais", "ENTER: confirmar / interagir", "ESC: pausar"};
    private float t;

    public ControlesScreen(Main jogo) {
        super(jogo);
    }

    @Override
    protected boolean pausavel() {
        return false;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (t >= 7f && !emTransicao()) transicao(() -> jogo.irPara(new SelecaoSalaScreen(jogo)));
    }

    @Override
    protected void desenhar() {
        gfx.textoCentro("CONTROLES", 228f, 224f, Gfx.TXT_GG, Cores.OURO);
        for (int i = 0; i < LINHAS.length; i++) {
            gfx.textoCentro(LINHAS[i], 228f, 182f - i * 24f, Gfx.TXT_M, Cores.BRANCO);
        }
    }
}