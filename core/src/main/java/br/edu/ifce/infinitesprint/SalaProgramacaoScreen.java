package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.Rectangle;

public class SalaProgramacaoScreen extends SalaBaseScreen {
    private enum Fase { EXPLORANDO, DIALOGO, FIM }

    private static final int ALVO_LINHA = 1;
    private static final int ALVO_COLUNA = 2;

    private final Rectangle zonaComputador;

    private Fase fase = Fase.EXPLORANDO;
    private DialogoBox dialogo;

    public SalaProgramacaoScreen(Main jogo) {
        super(jogo, 128f, 246f);
        for (int l = 0; l < LIN_Y.length; l++) {
            for (int c = 0; c < COL_X.length; c++) {
                adicionarUnidade(COL_X[c], LIN_Y[l], true);
            }
        }
        solidos.add(rectArte(64f, 63f, 64f, 35f));    // mesa do professor
        zonaComputador = rectArte(COL_X[ALVO_COLUNA] - 14f, LIN_Y[ALVO_LINHA] + 18f, 60f, 44f);
    }

    @Override
    protected void atualizar(float dt) {
        tempoSala += dt;
        switch (fase) {
            case EXPLORANDO:
                moverJogador(dt, !emTransicao());
                if (zonaComputador.contains(jogador.getX(), jogador.getY()) && Teclado.confirmar()) {
                    jogador.setDirecao(Jogador.Direcao.CIMA);
                    dialogo = new DialogoBox(RoteiroProgramacao.criar());
                    fase = Fase.DIALOGO;
                }
                break;
            case DIALOGO:
                dialogo.atualizar(dt);
                if (dialogo.isFinalizado()) {
                    fase = Fase.FIM;
                }
                break;
            case FIM:
                if (!emTransicao()) {
                    transicao(() -> jogo.irPara(new CorridaScreen(jogo, 1)));
                }
                break;
            default:
                break;
        }
    }

    @Override
    protected void desenhar() {
        desenharSala(gfx.assets.salaInformatica);

        int idx = 0;
        for (int l = 0; l < LIN_Y.length; l++) {
            for (int c = 0; c < COL_X.length; c++) {
                boolean alvo = l == ALVO_LINHA && c == ALVO_COLUNA;
                if (!alvo && (l + c) % 2 == 0) {
                    desenharEstudante(idx++, COL_X[c], LIN_Y[l]);
                }
            }
        }
        Sprites.professorParado(gfx, 1, wx(56f), wy(100f), false);

        if (fase == Fase.EXPLORANDO) {
            desenharSeta(COL_X[ALVO_COLUNA] + 16f, LIN_Y[ALVO_LINHA] - 2f);
        }
        jogador.desenhar(gfx, jogo.personagem);

        if (fase == Fase.EXPLORANDO) {
            gfx.texto("Ajude o professor com o computador!", 6f, 12f, Gfx.TXT, Cores.BRANCO);
            if (zonaComputador.contains(jogador.getX(), jogador.getY())) {
                desenharAviso("PRESSIONE ENTER PARA USAR O COMPUTADOR");
            }
        } else if (fase == Fase.DIALOGO) {
            dialogo.desenhar(gfx, 1, tempoSala);
        }
    }
}