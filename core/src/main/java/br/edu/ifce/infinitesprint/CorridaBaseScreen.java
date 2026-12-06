package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class CorridaBaseScreen extends BaseScreen {
    protected static final float DURACAO = 20f;
    protected static final float CHAO = CenarioCorredor.CHAO;

    private enum Fase { CORRENDO, CHEGANDO, PARADO }

    protected final int tipoProfessor;
    private final Cenario cenario;
    private final String titulo;
    private final Corredor corredor = new Corredor(CHAO);
    private final List<Obstaculo> obstaculos = new ArrayList<>();
    private final List<Moeda> moedas = new ArrayList<>();
    private final Random rng = new Random();

    private Fase fase = Fase.CORRENDO;
    private float tempo;
    private float distancia;
    private float velocidade = 150f;
    private float tempoAnim;
    private float proximoSpawn = 700f;
    private float portaoX;
    private float esperaPortao;
    private float aproximacao;
    private float profX = 28f;

    protected CorridaBaseScreen(Main jogo, Cenario cenario, int tipoProfessor, String titulo) {
        super(jogo);
        this.cenario = cenario;
        this.tipoProfessor = tipoProfessor;
        this.titulo = titulo;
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
        if (fase == Fase.CORRENDO) {
            tempo += dt;
        }
        float prog = Math.min(tempo / DURACAO, 1f);

        float base = 170f + 70f * prog;
        float alvo = base;
        if (fase == Fase.CORRENDO && Teclado.direitaPressionada()) alvo = base * 1.35f;
        if (corredor.estaTropecando()) alvo *= 0.35f;
        velocidade += (alvo - velocidade) * Math.min(1f, 6f * dt);

        if (fase == Fase.CHEGANDO) {
            float restante = portaoX - Corredor.FOLGA_PORTAO - distancia;
            if (restante <= 1f) {
                distancia = portaoX - Corredor.FOLGA_PORTAO;
                velocidade = 0f;
                fase = Fase.PARADO;
                esperaPortao = 0.9f;
            } else {
                velocidade = Math.min(velocidade, Math.max(30f, restante * 1.8f));
            }
        }

        corredor.atualizar(dt, Teclado.cimaPressionada(), Teclado.baixoPressionada(), fase == Fase.PARADO);
        distancia += velocidade * dt;

        if (fase == Fase.CORRENDO && tempo < DURACAO - 2.5f) {
            while (proximoSpawn < distancia + 760f) {
                float largura = criarPadrao(proximoSpawn, prog);
                proximoSpawn += largura + MathUtils.lerp(300f, 190f, prog) + rng.nextFloat() * 60f;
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
                    aproximacao = Math.min(4f, aproximacao + 1f);
                    break;
                }
            }
        }
        aproximacao = Math.max(0f, aproximacao - 0.25f * dt);

        final float limiteEsq = distancia - 200f;
        obstaculos.removeIf(o -> o.getCaixa().x + o.getCaixa().width < limiteEsq);
        moedas.removeIf(m -> m.getCaixa().x + 20f < limiteEsq);

        float alvoProf = fase == Fase.CORRENDO ? 28f + aproximacao * 18f : -70f;
        profX += (alvoProf - profX) * Math.min(1f, 3f * dt);

        if (!emTransicao()) {
            if (fase == Fase.CORRENDO && tempo >= DURACAO) {
                if (terminaNoPortao()) {
                    fase = Fase.CHEGANDO;
                    portaoX = distancia + (Gfx.LARGURA - Corredor.X_TELA) + 30f;
                    final float limite = portaoX - 150f;
                    obstaculos.removeIf(o -> o.getCaixa().x > limite);
                    moedas.removeIf(m -> m.getCaixa().x > limite + 100f);
                } else {
                    final float d = distancia;
                    transicao(() -> jogo.irPara(criarProximaTela(d)));
                }
            } else if (fase == Fase.PARADO) {
                esperaPortao -= dt;
                if (esperaPortao <= 0f) {
                    final float d = distancia;
                    transicao(() -> jogo.irPara(criarProximaTela(d)));
                }
            }
        }
    }

    private float criarPadrao(float x, float prog) {
        int sorteio = rng.nextInt(100);
        if (prog > 0.45f && sorteio < 25) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.PULAR, rng.nextInt(3), x + 60f, CHAO));
            arco(x + 22f, 6);
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.AGACHAR, rng.nextInt(2), x + 250f, CHAO));
            fileira(x + 252f, 3, 14f, 4f);
            return 310f;
        } else if (sorteio < 45) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.PULAR, rng.nextInt(3), x + 60f, CHAO));
            arco(x + 22f, 6);
            return 160f;
        } else if (sorteio < 65) {
            obstaculos.add(new Obstaculo(Obstaculo.Tipo.AGACHAR, rng.nextInt(2), x + 30f, CHAO));
            fileira(x + 22f, 5, 16f, 4f);
            return 110f;
        } else if (sorteio < 80) {
            fileira(x, 6, 24f, 40f);
            return 144f;
        } else if (sorteio < 92) {
            fileira(x, 7, 20f, 4f);
            return 140f;
        } else {
            for (int i = 0; i < 6; i++) {
                moedas.add(new Moeda(x + i * 22f, CHAO + 6f + i * 9f, rng.nextFloat() * 6f));
            }
            return 132f;
        }
    }

    private void arco(float xInicio, int n) {
        for (int i = 0; i < n; i++) {
            float altura = 10f + MathUtils.sin(MathUtils.PI * i / (n - 1)) * 46f;
            moedas.add(new Moeda(xInicio + i * 24f, CHAO + altura, rng.nextFloat() * 6f));
        }
    }

    private void fileira(float xInicio, int n, float passo, float alturaDoChao) {
        for (int i = 0; i < n; i++) {
            moedas.add(new Moeda(xInicio + i * passo, CHAO + alturaDoChao, rng.nextFloat() * 6f));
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
            if (sx > -20f && sx < Gfx.LARGURA + 20f) {
                m.desenhar(gfx, sx, tempoAnim);
            }
        }
        for (Obstaculo o : obstaculos) {
            float sx = o.getCaixa().x - distancia + Corredor.X_TELA;
            if (sx > -60f && sx < Gfx.LARGURA + 20f) {
                cenario.desenharObstaculo(gfx, o, sx);
            }
        }
        if (profX > -50f) {
            Sprites.professorLateral(gfx, profX, CHAO, tipoProfessor, tempoAnim);
        }
        corredor.desenhar(gfx);
        desenharHud();
    }

    private void desenharHud() {
        gfx.rect(8f, 324f, 100f, 28f, Cores.PRETO, 0.6f);
        Moeda.desenharIcone(gfx, 16f, 331f, tempoAnim);
        gfx.texto("x " + jogo.moedas.getTotal(), 40f, 347f, 1.3f, Cores.OURO_CLARO);

        float restante = Math.max(0f, DURACAO - tempo);
        gfx.rect(404f, 324f, 228f, 28f, Cores.PRETO, 0.6f);
        gfx.texto(titulo, 412f, 349f, 0.8f, Cores.CINZA_CLARO);
        gfx.texto((int) Math.ceil(restante) + "s", 596f, 349f, 0.95f, Cores.BRANCO);
        gfx.rect(412f, 330f, 180f, 6f, Cores.CINZA_ESCURO);
        gfx.rect(412f, 330f, 180f * Math.min(tempo / DURACAO, 1f), 6f, Cores.VERDE);

        if (tempo < 6f) {
            gfx.rect(60f, 8f, 520f, 22f, Cores.PRETO, 0.6f);
            gfx.textoCentro("D: correr mais    W: pular    S: agachar    ESC: pausar", 320f, 25f, 0.85f, Cores.BRANCO);
        }
    }
}