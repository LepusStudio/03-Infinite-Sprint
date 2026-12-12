package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class SalaAulaScreen extends SalaBaseScreen {
    private enum Fase { EXPLORANDO, SENTANDO, PERGUNTA, REACAO, DIALOGO, FUGA }

    private DialogoBox dialogo;
    private float profX = wx(56f);
    private float profY = wy(100f);

    private static final int LIVRE_LINHA = 1;
    private static final int LIVRE_COLUNA = 2;

    private final Rectangle zonaCadeira;
    private final float sentarX;
    private final float sentarY;

    private Fase fase = Fase.EXPLORANDO;
    private PerguntaPainel painel;
    private PerguntaPainel.Resultado resultado;
    private float tFase;
    private float origemX;
    private float origemY;

    public SalaAulaScreen(Main jogo) {
        super(jogo, 128f, 246f);
        for (int l = 0; l < LIN_Y.length; l++) {
            for (int c = 0; c < COL_X.length; c++) {
                adicionarUnidade(COL_X[c], LIN_Y[l], !(l == LIVRE_LINHA && c == LIVRE_COLUNA));
            }
        }
        solidos.add(rectArte(64f, 63f, 64f, 35f));
        float ux = COL_X[LIVRE_COLUNA];
        float uy = LIN_Y[LIVRE_LINHA];
        zonaCadeira = rectArte(ux - 14f, uy + 18f, 60f, 44f);
        sentarX = wx(ux + 16f);
        sentarY = wy(uy + 36f);
    }

    @Override
    protected void atualizar(float dt) {
        tempoSala += dt;
        switch (fase) {
            case EXPLORANDO:
                moverJogador(dt, !emTransicao());
                if (zonaCadeira.contains(jogador.getX(), jogador.getY()) && Teclado.confirmar()) {
                    fase = Fase.SENTANDO;
                    tFase = 0f;
                    origemX = jogador.getX();
                    origemY = jogador.getY();
                    jogador.setDirecao(Jogador.Direcao.CIMA);
                }
                break;
            case SENTANDO:
                tFase += dt;
                float p = Math.min(1f, tFase / 0.6f);
                if (p < 1f) {
                    jogador.setPosicao(MathUtils.lerp(origemX, sentarX, p), MathUtils.lerp(origemY, wy(LIN_Y[LIVRE_LINHA] + 40f), p));
                } else {
                    jogador.setPosicao(sentarX, sentarY);
                    jogador.setSentado(true);
                }
                if (tFase >= 1.3f) {
                	painel = new PerguntaPainel(jogo.perguntas.sortear());
                    fase = Fase.PERGUNTA;
                }
                break;
            case PERGUNTA:
                painel.atualizar(dt);
                if (painel.terminou()) {
                    resultado = painel.getResultado();
                    fase = Fase.REACAO;
                    tFase = 0f;
                }
                break;
            case REACAO:
                tFase += dt;
                if ((tFase >= 2.6f || (tFase > 0.9f && Teclado.confirmar())) && !emTransicao()) {
                    dialogo = new DialogoBox(roteiro(resultado == PerguntaPainel.Resultado.ACERTOU));
                    fase = Fase.DIALOGO;
                }
                break;
            case DIALOGO:
                dialogo.atualizar(dt);
                if (dialogo.isFinalizado()) {
                    fase = Fase.FUGA;
                    tFase = 0f;
                    jogador.setSentado(false);
                }
                break;
            case FUGA:
                tFase += dt;
                float alvoY = 20f;
                jogador.setPosicao(jogador.getX(), Math.max(alvoY, jogador.getY() - 60f * dt));
                profX += (jogador.getX() - profX) * Math.min(1f, 1.6f * dt);
                profY += (jogador.getY() + 20f - profY) * Math.min(1f, 1.6f * dt);
                if (tFase >= 2f && !emTransicao()) {
                    transicao(() -> jogo.irPara(new CorridaScreen(jogo, 0)));
                }
                break;
            default:
                break;
        }
    }

    @Override
    protected void desenhar() {
        desenharSala(gfx.assets.salaFisica);

        int idx = 0;
        for (int l = 0; l < LIN_Y.length; l++) {
            for (int c = 0; c < COL_X.length; c++) {
                if (!(l == LIVRE_LINHA && c == LIVRE_COLUNA)) {
                    desenharEstudante(idx++, COL_X[c], LIN_Y[l]);
                }
            }
        }
        if (fase == Fase.FUGA) {
            Sprites.professorCorrendo(gfx, 0, profX, profY, tempoSala);
        } else {
            Sprites.professorParado(gfx, 0, profX, profY, false);
        }

        if (fase == Fase.EXPLORANDO) {
            desenharSeta(COL_X[LIVRE_COLUNA] + 16f, LIN_Y[LIVRE_LINHA] + 6f);
        }
        jogador.desenhar(gfx, jogo.personagem);

        if (fase == Fase.EXPLORANDO) {
            gfx.texto("Encontre a única cadeira livre!", 6f, 12f, Gfx.TXT, Cores.BRANCO);
            if (zonaCadeira.contains(jogador.getX(), jogador.getY())) {
                desenharAviso("PRESSIONE ENTER PARA SENTAR");
            }
        } else if (fase == Fase.PERGUNTA) {
            painel.desenhar(gfx);
        } else if (fase == Fase.REACAO) {
            desenharReacao();
        } else if (fase == Fase.DIALOGO) {
            dialogo.desenhar(gfx, 0, tempoSala);
        }
    }

    private static java.util.List<LinhaDialogo> roteiro(boolean acertou) {
        java.util.List<LinhaDialogo> l = new java.util.ArrayList<>();
        l.add(LinhaDialogo.professor(acertou ? "Sabichão aqui não tem vez!"
                : "Errou?! Eu expliquei isso a aula inteira!", Sprites.Humor.BRAVO));
        l.add(LinhaDialogo.aluno("Calma, professora Jessyca, foi sem querer..."));
        l.add(LinhaDialogo.professor("VOLTA AQUI AGORA!!!", Sprites.Humor.BRAVO));
        l.add(LinhaDialogo.narrador("A professora está furiosa. CORRA!"));
        return l;
    }

    private void desenharReacao() {
        boolean acertou = resultado == PerguntaPainel.Resultado.ACERTOU;
        gfx.rect(0f, 0f, Gfx.LARGURA, Gfx.ALTURA, Cores.PRETO, 0.7f);
        gfx.rect(128f, 52f, 200f, 164f, Cores.CINZA_ESCURO);
        gfx.borda(128f, 52f, 200f, 164f, 2f, acertou ? Cores.VERDE : Cores.VERMELHO);
        Sprites.cabecaProfessor(gfx, 0, 228f, 160f, 3.5f, Sprites.Humor.BRAVO, tempoSala);

        String titulo;
        if (acertou) {
            titulo = "RESPOSTA CORRETA!";
        } else if (resultado == PerguntaPainel.Resultado.TEMPO) {
            titulo = "TEMPO ESGOTADO!";
        } else {
            titulo = "RESPOSTA ERRADA!";
        }
        gfx.textoCentro(titulo, 228f, 106f, Gfx.TXT_G, acertou ? Cores.VERDE : Cores.VERMELHO);
        gfx.textoCentro(acertou ? "Sabichão aqui não tem vez!"
                : "O professor não gostou nada disso... CORRA!", 228f, 84f, Gfx.TXT, Cores.BRANCO);
        if (tFase > 0.9f) {
            gfx.textoCentro("ENTER para continuar", 228f, 66f, Gfx.TXT, Cores.CINZA_CLARO);
        }
    }
}
