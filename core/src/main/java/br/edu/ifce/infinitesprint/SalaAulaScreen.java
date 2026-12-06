package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class SalaAulaScreen extends SalaBaseScreen {
    private enum Fase { EXPLORANDO, SENTANDO, PERGUNTA, REACAO }

    private static final float CADEIRA_X = 335f;
    private static final float CADEIRA_Y = 104f;
    private static final Color[] CAMISAS = {Cores.VERMELHO, Cores.VERDE, Cores.AMARELO, Cores.ROXO, Cores.CINZA};
    private static final Color[] CABELOS = {Cores.CABELO_ESCURO, Cores.CABELO_CASTANHO, Cores.CABELO_LOIRO};

    private final Rectangle zonaCadeira = new Rectangle(295f, 78f, 80f, 52f);

    private Fase fase = Fase.EXPLORANDO;
    private PerguntaPainel painel;
    private PerguntaPainel.Resultado resultado;
    private float tFase;
    private float origemX;
    private float origemY;

    public SalaAulaScreen(Main jogo) {
        super(jogo, 580f, 40f);
        montarObjetos();
    }

    private void montarObjetos() {
        float[] colX = {60f, 180f, 300f, 420f};
        float[] linhaY = {32f, 102f, 172f};
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 4; c++) {
                final float ux = colX[c];
                final float uy = linhaY[r];
                final boolean livre = (r == 1 && c == 2);
                final int idx = r * 4 + c;
                solidos.add(new Rectangle(ux, uy + 18f, 70f, 22f));
                if (!livre) {
                    solidos.add(new Rectangle(ux + 25f, uy, 20f, 16f));
                }
                objetos.add(new ObjetoCena(uy, () -> desenharUnidade(ux, uy, livre, idx)));
            }
        }
        // professor e sua mesa
        solidos.add(new Rectangle(520f, 200f, 90f, 26f));
        objetos.add(new ObjetoCena(232f, () -> Sprites.professorFrente(gfx, 500f, 232f, 0)));
        objetos.add(new ObjetoCena(200f, () -> {
            Mobiliario.mesa(gfx, 520f, 200f, 90f);
            gfx.rect(540f, 216f, 24f, 6f, Cores.BRANCO);
            gfx.rect(572f, 216f, 12f, 8f, Cores.VERMELHO);
        }));
    }

    private void desenharUnidade(float ux, float uy, boolean livre, int idx) {
        Mobiliario.mesa(gfx, ux, uy + 18f, 70f);
        Mobiliario.cadeira(gfx, ux + 25f, uy, livre);
        if (!livre) {
            Sprites.alunoDeCostas(gfx, ux + 35f, uy + 4f, CAMISAS[idx % CAMISAS.length], CABELOS[idx % CABELOS.length]);
        } else if (fase == Fase.EXPLORANDO) {
            float b = MathUtils.sin(tempoSala * 5f) * 3f;
            gfx.rect(ux + 31f, uy + 48f + b, 8f, 3f, Cores.OURO);
            gfx.rect(ux + 33f, uy + 45f + b, 4f, 3f, Cores.OURO);
            gfx.rect(ux + 34f, uy + 43f + b, 2f, 2f, Cores.OURO);
        }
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
                jogador.setPosicao(MathUtils.lerp(origemX, CADEIRA_X, p), MathUtils.lerp(origemY, CADEIRA_Y, p));
                if (p >= 1f) {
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
                    transicao(() -> jogo.irPara(new CorridaScreen(jogo, 0)));
                }
                break;
            default:
                break;
        }
    }

    @Override
    protected void desenhar() {
        desenharPiso(Cores.PISO_FISICA_A, Cores.PISO_FISICA_B);
        desenharParede(Cores.PAREDE_SALA, Cores.PAREDE_SALA_ESCURA);

        // quadro
        gfx.rect(170f, 270f, 300f, 4f, Cores.MADEIRA);
        gfx.rect(170f, 272f, 300f, 78f, Cores.MADEIRA_ESCURA);
        gfx.rect(176f, 278f, 288f, 66f, Cores.QUADRO_VERDE);
        gfx.texto("F = m . a        v = d / t", 190f, 336f, 1.1f, Cores.BRANCO);
        gfx.texto("E = m . c^2      2x + 6 = 20", 190f, 312f, 1.1f, Cores.BRANCO);
        gfx.texto("a^2 + b^2 = c^2", 190f, 290f, 1.1f, Cores.CINZA_CLARO);
        // janela e relogio
        gfx.rect(30f, 276f, 96f, 64f, Cores.BRANCO);
        gfx.rect(34f, 280f, 88f, 56f, Cores.VIDRO);
        gfx.rect(76f, 280f, 4f, 56f, Cores.BRANCO);
        gfx.rect(520f, 296f, 34f, 34f, Cores.BRANCO);
        gfx.rect(524f, 300f, 26f, 26f, Cores.CINZA_CLARO);
        gfx.rect(536f, 312f, 2f, 10f, Cores.PRETO);
        gfx.rect(536f, 312f, 8f, 2f, Cores.PRETO);
        // porta lateral
        gfx.rect(626f, 20f, 14f, 60f, Cores.MADEIRA_ESCURA);
        gfx.rect(628f, 50f, 3f, 3f, Cores.OURO);

        desenharObjetosEJogador();

        if (fase == Fase.EXPLORANDO) {
            gfx.texto("Encontre a única cadeira livre!   W A S D: andar", 8f, 24f, 0.85f, Cores.BRANCO);
            if (zonaCadeira.contains(jogador.getX(), jogador.getY())) {
                desenharAviso("PRESSIONE ENTER PARA SENTAR");
            }
        } else if (fase == Fase.PERGUNTA) {
            painel.desenhar(gfx);
        } else if (fase == Fase.REACAO) {
            desenharReacao();
        }
    }

    private void desenharReacao() {
        boolean acertou = resultado == PerguntaPainel.Resultado.ACERTOU;
        gfx.rect(0f, 0f, Gfx.LARGURA, Gfx.ALTURA, Cores.PRETO, 0.7f);
        gfx.rect(220f, 120f, 200f, 200f, Cores.CINZA_ESCURO);
        gfx.borda(220f, 120f, 200f, 200f, 3f, acertou ? Cores.VERDE : Cores.VERMELHO);
        Sprites.cabecaProfessor(gfx, 320f, 232f, 6f, 0, acertou ? Sprites.Humor.FELIZ : Sprites.Humor.BRAVO, tempoSala);

        String titulo;
        if (acertou) {
            titulo = "RESPOSTA CORRETA!";
        } else if (resultado == PerguntaPainel.Resultado.TEMPO) {
            titulo = "TEMPO ESGOTADO!";
        } else {
            titulo = "RESPOSTA ERRADA!";
        }
        gfx.textoCentro(titulo, 320f, 110f, 2f, acertou ? Cores.VERDE : Cores.VERMELHO);
        gfx.textoCentro(acertou ? "Muito bem! Mas o sinal tocou... corra!"
                : "O professor não gostou nada disso... CORRA!", 320f, 70f, 1f, Cores.BRANCO);
        if (tFase > 0.9f) {
            gfx.textoCentro("ENTER para continuar", 320f, 46f, 0.8f, Cores.CINZA_CLARO);
        }
    }
}