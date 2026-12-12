package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.Rectangle;

public class Corredor {
    public static final float X_TELA = 160f;
    public static final float FOLGA_PORTAO = 40f;

    private static final float GRAVIDADE = -800f;
    private static final float VEL_PULO = 240f;
    private static final float LARGURA_CAIXA = 18f;
    private static final float ALTURA_EM_PE = 42f;
    private static final float ALTURA_AGACHADO = 30f;

    private final float chao;
    private float altura;
    private float vy;
    private boolean agachado;
    private boolean parado;
    private float invulneravel;
    private float tropeco;
    private float tempoAnim;
    private final Rectangle caixa = new Rectangle();

    public Corredor(float chao) {
        this.chao = chao;
    }

    public void atualizar(float dt, boolean pular, boolean agachar, boolean parado) {
        this.parado = parado;
        tempoAnim += dt;
        if (invulneravel > 0f) invulneravel -= dt;
        if (tropeco > 0f) tropeco -= dt;

        if (altura > 0f) {
            vy += GRAVIDADE * dt;
            altura += vy * dt;
            if (altura <= 0f) {
                altura = 0f;
                vy = 0f;
            }
            agachado = false;
        } else {
            altura = 0f;
            vy = 0f;
            boolean livre = !parado && tropeco <= 0f;
            agachado = livre && agachar;
            if (livre && pular && !agachar) {
                vy = VEL_PULO;
                altura = 0.01f;
                agachado = false;
            }
        }
    }

    public void tropecar() {
        tropeco = 0.7f;
        invulneravel = 1.6f;
        agachado = false;
    }

    public boolean isInvulneravel() { return invulneravel > 0f; }
    public boolean estaTropecando() { return tropeco > 0f; }

    public Rectangle getCaixa(float distancia) {
        caixa.set(distancia - LARGURA_CAIXA / 2f, chao + altura, LARGURA_CAIXA,
                agachado ? ALTURA_AGACHADO : ALTURA_EM_PE);
        return caixa;
    }

    private Sprites.Pose pose() {
        if (parado) return Sprites.Pose.PARADO;
        if (tropeco > 0f) return Sprites.Pose.TROPECO;
        if (altura > 0f) return Sprites.Pose.PULANDO;
        if (agachado) return Sprites.Pose.AGACHADO;
        return Sprites.Pose.CORRENDO;
    }

    public void desenhar(Gfx g, Personagem skin) {
        if (invulneravel > 0f && ((int) (tempoAnim * 14f)) % 2 == 0) {
            return;
        }
        Sprites.alunoLateral(g, skin, X_TELA, chao + altura, pose(), tempoAnim);
    }
}