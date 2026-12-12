package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class CorridaBaseScreen extends BaseScreen {
    protected static final float DURACAO = 20f;

    private enum Fase { CORRENDO, CHEGANDO, PARADO }

    protected final int tipoProfessor;
    private final Cenario cenario;
    private final String titulo;
    private final float chao;
    private final Corredor corredor;
    private final List<Obstaculo> obstaculos = new ArrayList<>();
    private final List<Moeda> moedas = new ArrayList<>();
    private final Random rng = new Random();

    private Fase fase = Fase.CORRENDO;
    private float tempo;
    private float distancia;
    private float velocidade = 60f;
    private float tempoAnim;
    private float proximoSpawn = 300f;
    private float portaoX;
    private float esperaPortao;
    private float profX = Corredor.X_TELA - 135f;

    protected CorridaBaseScreen(Main jogo, Cenario cenario, int tipoProfessor, String titulo) {
        super(jogo);
        this.cenario = cenario;
        this.tipoProfessor = tipoProfessor;
        this.titulo = titulo;
        this.chao = cenario.getChaoY();
        this.corredor = new Corredor(chao);
    }

    protected abstract Screen criarProximaTela(float distanciaFinal);

    protected boolean terminaNoPortao() {
        return false;
    }

    protected void desenharPortao(float sx) {
    }

    @Override
    protected void atualizar(float dt) {
        tempoAnim += dt;
        if (jogo.colisoes >= 3) {
            profX += (Corredor.X_TELA - 22f - profX) * Math.min(1f, 3f * dt);
            if (Teclado.confirmar() && !emTransicao()) transicao(jogo::irParaMenu);
            return;
        }
        if (fase == Fase.CORRENDO) {
            tempo += dt;
        }
        float prog = Math.min(tempo / DURACAO, 1f);

        float base = 64f + 26f * prog;
        float alvo = base;
        if (fase == Fase.CORRENDO && Teclado.direitaPressionada()) alvo = base * 1.35f;
        if (corredor.estaTropecando()) alvo *= 0.35f;
        velocidade += (alvo - velocidade) * Math.min(1f, 6f * dt);

        if (fase == Fase.CHEGANDO) {
            float restante = portaoX - Corredor.FOLGA_PORTAO - distancia;
            if (restante <= 0.5f) {
                distancia = portaoX - Corredor.FOLGA_PORTAO;
                velocidade = 0f;
                fase = Fase.PARADO;
                esperaPortao = 0.9f;
            } else {
                velocidade = Math.min(velocidade, Math.max(14f, restante * 1.8f));
            }
        }

        corredor.atualizar(dt, Teclado.cimaPressionada(), Teclado.baixoPressionada(), fase == Fase.PARADO);
        distancia += velocidade * dt;

        if (fase == Fase.CORRENDO && tempo < DURACAO - 2.5f) {
            while (proximoSpawn < distancia + 460f) {
                float largura = criarPadrao(proximoSpawn, prog);
                proximoSpawn += largura + MathUtils.lerp(150f, 100f, prog) + rng.nextFloat() * 30f;
            }
        }

        Rectangle jogadorCaixa = corredor.getCaixa(distancia);
        for (Moeda m : moedas) {
            if (!m.isColetada() && m.getCaixa().overlaps(jogadorCaixa)) {
                m.coletar();
                jogo.moedas.adicionar(1);
            }
        }
        if (!corredor.isInvulneravel()) {
            for (Obstaculo o : obstaculos) {
                if (o.getCaixa().overlaps(jogadorCaixa)) {
                    corredor.tropecar();
                    jogo.colisoes++;
                    if (jogo.colisoes == 3) jogo.sessao.reiniciarMusica();
                    break;
                }
            }
        }
        final float limiteEsq = distancia - 100f;
        obstaculos.removeIf(o -> o.getCaixa().x + o.getCaixa().width < limiteEsq);
        moedas.removeIf(m -> m.getCaixa().x + 12f < limiteEsq);

        float alvoProf = fase == Fase.CORRENDO ? Corredor.X_TELA - (135f - 38f * jogo.colisoes) : -40f;
        profX += (alvoProf - profX) * Math.min(1f, 3f * dt);

        if (!emTransicao()) {
            if (fase == Fase.CORRENDO && tempo >= DURACAO) {
                if (terminaNoPortao()) {
                    fase = Fase.CHEGANDO;
                    portaoX = distancia + (Gfx.LARGURA - Corredor.X_TELA) + 10f;
                    final float limite = portaoX - 60f;
                    obstaculos.removeIf(o -> o.getCaixa().x > limite);
                    moedas.removeIf(m -> m.getCaixa().x > limite + 30f);
                } else {
                    final float d = distancia;
                    concluir(d);
                }
            } else if (fase == Fase.PARADO) {
                esperaPortao -= dt;
                if (esperaPortao <= 0f) {
                    final float d = distancia;
                    concluir(d);
                }
            }
        }
    }

    private void concluir(final float d) {
        jogo.distanciaPx += d;
        transicao(() -> jogo.irPara(criarProximaTela(d)));
    }

    private float criarPadrao(float x, float prog) {
        int sorteio = rng.nextInt(100);
        if (prog > 0.45f && sorteio < 25) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.PULAR, rng.nextInt(3), x + 24f, chao));
            arco(x + 9f, 6);
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.AGACHAR, rng.nextInt(2), x + 100f, chao));
            fileira(x + 102f, 3, 8f, 3f);
            return 130f;
        } else if (sorteio < 45) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.PULAR, rng.nextInt(3), x + 24f, chao));
            arco(x + 9f, 6);
            return 66f;
        } else if (sorteio < 65) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.AGACHAR, rng.nextInt(2), x + 12f, chao));
            fileira(x + 8f, 5, 8f, 3f);
            return 50f;
        } else if (sorteio < 80) {
            fileira(x, 6, 10f, 22f);
            return 60f;
        } else if (sorteio < 92) {
            fileira(x, 7, 10f, 3f);
            return 70f;
        } else {
            for (int i = 0; i < 6; i++) {
                moedas.add(new Moeda(x + i * 9f, chao + 3f + i * 4f, rng.nextFloat() * 6f));
            }
            return 54f;
        }
    }

    private void arco(float xInicio, int n) {
        for (int i = 0; i < n; i++) {
            float altura = 4f + MathUtils.sin(MathUtils.PI * i / (n - 1)) * 24f;
            moedas.add(new Moeda(xInicio + i * 10f, chao + altura, rng.nextFloat() * 6f));
        }
    }

    private void fileira(float xInicio, int n, float passo, float alturaDoChao) {
        for (int i = 0; i < n; i++) {
            moedas.add(new Moeda(xInicio + i * passo, chao + alturaDoChao, rng.nextFloat() * 6f));
        }
    }

    @Override
    protected void desenhar() {
        cenario.desenharFundo(gfx, distancia);
        if (fase != Fase.CORRENDO) {
            desenharPortao(portaoX - distancia + Corredor.X_TELA);
        }
        for (Moeda m : moedas) {
            float sx = m.getCaixa().x - distancia + Corredor.X_TELA;
            if (sx > -12f && sx < Gfx.LARGURA + 12f) {
                m.desenhar(gfx, sx, tempoAnim);
            }
        }
        for (Obstaculo o : obstaculos) {
            float sx = o.getCaixa().x - distancia + Corredor.X_TELA;
            if (sx > -30f && sx < Gfx.LARGURA + 10f) {
                cenario.desenharObstaculo(gfx, o, sx);
            }
        }
        if (profX > -30f) {
            Sprites.professorCorrendo(gfx, tipoProfessor, profX, chao, tempoAnim);
        }
        corredor.desenhar(gfx, jogo.personagem);
        desenharHud();
        gfx.texto("COLISÕES: " + jogo.colisoes + "/3", 10f, 218f, Gfx.TXT_M, Cores.BRANCO);
        if (jogo.colisoes >= 3) {
            gfx.rect(60f, 150f, 336f, 60f, Cores.PRETO, 0.8f);
            gfx.textoCentro("VOCÊ FOI PEGO! FIM DE JOGO", 228f, 196f, Gfx.TXT_M, Cores.VERMELHO);
            gfx.textoCentro("ENTER: voltar ao menu", 228f, 170f, Gfx.TXT_M, Cores.BRANCO);
        }
    }

    private void desenharHud() {
        gfx.texto(titulo, 10f, 244f, Gfx.TXT_M, Cores.CINZA_CLARO);
        Moeda.desenharIcone(gfx, 350f, 232f, tempoAnim);
        gfx.textoAjustado("MOEDAS: " + jogo.moedas.getTotal(), 350f, 244f, 100f, Gfx.TXT_M, Cores.OURO_CLARO);
    }
}
