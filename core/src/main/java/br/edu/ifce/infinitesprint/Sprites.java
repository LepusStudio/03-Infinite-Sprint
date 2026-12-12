package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;

public final class Sprites {
    public enum Pose { PARADO, CORRENDO, PULANDO, AGACHADO, TROPECO, COMEMORANDO }

    public enum Humor { NEUTRO, BRAVO, FELIZ }

    private Sprites() {}

    private static float w() { return Assets.CEL_W; }

    public static void alunoLateral(Gfx g, Personagem p, float x, float yPe, Pose pose, float t) {
        alunoLateral(g, p, x, yPe, pose, t, 1f);
    }

    public static void alunoLateral(Gfx g, Personagem p, float x, float yPe, Pose pose, float t, float escala) {
        Assets a = g.assets;
        boolean completo = a.temLinha2(p);
        TextureRegion r;
        float escY = 1f;
        float salto = 0f;
        switch (pose) {
            case CORRENDO:
                r = a.quadro(p, 0, 1 + ((int) (t * 10f)) % 4);
                break;
            case PULANDO:
                r = completo ? a.quadro(p, 1, 2) : a.quadro(p, 0, 2);
                break;
            case AGACHADO:
                if (completo) {
                    r = a.quadro(p, 1, 4);
                } else {
                    r = a.quadro(p, 0, 0);
                    escY = 0.75f;
                }
                break;
            case TROPECO:
                r = completo ? a.quadro(p, 1, 1) : a.quadro(p, 0, 1);
                break;
            case COMEMORANDO:
                salto = Math.abs(MathUtils.sin(t * 7f)) * 6f * escala;
                r = (salto > 3f * escala && completo) ? a.quadro(p, 1, 2) : a.quadro(p, 0, 0);
                break;
            case PARADO:
            default:
                r = a.quadro(p, 0, 0);
                break;
        }
        g.rect(x - 8f * escala, yPe - 1f, 16f * escala, 2f, Cores.PRETO, 0.25f);
        g.desenhar(r, x - w() / 2f * escala, yPe + salto, w() * escala, Assets.CEL_H * escY * escala, false);
    }

    public static void alunoTopDown(Gfx g, Personagem p, float x, float yPe, Jogador.Direcao dir,
                                    boolean andando, float t) {
        Assets a = g.assets;
        boolean completo = a.temLinha2(p);
        TextureRegion r;
        boolean espelhar = false;
        float bob = 0f;
        switch (dir) {
            case CIMA:
                r = completo ? a.quadro(p, 1, 0) : a.quadro(p, 0, 0);
                bob = andando ? ((int) (t * 8f)) % 2 : 0f;
                break;
            case DIREITA:
                r = andando ? a.quadro(p, 0, 1 + ((int) (t * 10f)) % 4) : a.quadro(p, 0, 0);
                break;
            case ESQUERDA:
                r = andando ? a.quadro(p, 0, 1 + ((int) (t * 10f)) % 4) : a.quadro(p, 0, 0);
                espelhar = true;
                break;
            case BAIXO:
            default:
                r = a.quadro(p, 0, 0);
                bob = andando ? ((int) (t * 8f)) % 2 : 0f;
                break;
        }
        g.rect(x - 9f, yPe - 1f, 18f, 2f, Cores.PRETO, 0.25f);
        g.desenhar(r, x - w() * 0.4f, yPe + bob, w() * 0.8f, Assets.CEL_H * 0.8f, espelhar);
    }

    public static void alunoSentado(Gfx g, Personagem p, float x, float y) {
        TextureRegion r = g.assets.costasSentado(p);
        g.desenhar(r, x - w() * 0.4f, y, r.getRegionWidth() * 0.8f, r.getRegionHeight() * 0.8f, false);
    }

    public static void professorParado(Gfx g, int tipo, float x, float yPe, boolean espelhar) {
        g.rect(x - 8f, yPe - 1f, 16f, 2f, Cores.PRETO, 0.25f);
        g.desenhar(g.assets.professor(tipo, 0), x - 16f, yPe, 32f, 38.4f, espelhar);
    }

    public static void professorCorrendo(Gfx g, int tipo, float x, float yPe, float t) {
        g.rect(x - 9f, yPe - 1f, 18f, 2f, Cores.PRETO, 0.25f);
        g.desenhar(g.assets.professor(tipo, 2 + ((int) (t * 9f)) % 4), x - 20f, yPe, 40f, 48f, false);
    }

    public static void cabecaProfessor(Gfx g, int tipo, float cx, float cy, float esc, Humor humor, float t) {
        TextureRegion r = g.assets.cabecaProfessor(tipo);
        float w = r.getRegionWidth() * esc;
        float h = r.getRegionHeight() * esc;
        float x = cx - w / 2f;
        float y = cy - h / 2f;
        Color tint = Cores.BRANCO;
        if (humor == Humor.BRAVO) {
            x += MathUtils.sin(t * 45f) * esc * 0.4f;
            tint = Cores.TINT_BRAVO;
        } else if (humor == Humor.FELIZ) {
            y += Math.abs(MathUtils.sin(t * 6f)) * esc * 1.5f;
        }
        g.desenhar(r, x, y, w, h, false, tint);

        if (humor == Humor.BRAVO) {
            float vx = x + w - esc * 5f;
            float vy = y + h - esc * 4f;
            g.rect(vx, vy + esc, esc * 3f, esc, Cores.VERMELHO);
            g.rect(vx + esc, vy, esc, esc * 3f, Cores.VERMELHO);
        } else if (humor == Humor.FELIZ) {
            brilho(g, x - esc * 2f, y + h - esc * 3f, esc, t);
            brilho(g, x + w + esc, y + h - esc * 6f, esc, t + 0.3f);
            brilho(g, x + w * 0.5f, y + h + esc, esc, t + 0.6f);
        }
    }

    private static void brilho(Gfx g, float x, float y, float e, float t) {
        float s = (((int) (t * 4f)) % 2 == 0) ? e : e * 0.7f;
        g.rect(x, y + s, s * 3f, s, Cores.OURO_CLARO);
        g.rect(x + s, y, s, s * 3f, Cores.OURO_CLARO);
    }
}
