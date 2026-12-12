package br.edu.ifce.infinitesprint;

import java.util.List;

public class DialogoBox {
    private static final float LETRAS_POR_SEGUNDO = 45f;

    private final List<LinhaDialogo> linhas;
    private int indice;
    private float tempo;

    public DialogoBox(List<LinhaDialogo> linhas) {
        this.linhas = linhas;
    }

    public boolean isFinalizado() {
        return indice >= linhas.size();
    }

    public void atualizar(float dt) {
        if (isFinalizado()) return;
        tempo += dt;
        if (Teclado.confirmar()) {
            int total = linhas.get(indice).texto.length();
            if (tempo * LETRAS_POR_SEGUNDO < total) {
                tempo = 999f;
            } else {
                indice++;
                tempo = 0f;
            }
        }
    }

    public void desenhar(Gfx g, int tipoProfessor, float t) {
        if (isFinalizado()) return;
        LinhaDialogo l = linhas.get(indice);
        g.rect(8f, 6f, 440f, 70f, Cores.PRETO, 0.9f);
        g.borda(8f, 6f, 440f, 70f, 2f, Cores.CINZA_CLARO);
        g.rect(8f, 76f, 90f, 14f, Cores.CORR_AZUL);
        g.textoCentro(l.professor ? (tipoProfessor == 0 ? "JESSYCA" : "ROGER") : l.quem, 53f, 88f, Gfx.TXT, Cores.BRANCO);

        float xTexto = 18f;
        if (l.professor) {
            g.rect(14f, 12f, 66f, 58f, Cores.CINZA_ESCURO);
            Sprites.cabecaProfessor(g, tipoProfessor, 47f, 41f, 2f, l.humor, t);
            xTexto = 92f;
        }
        int visiveis = Math.min(l.texto.length(), (int) (tempo * LETRAS_POR_SEGUNDO));
        g.textoQuebradoAjustado(l.texto.substring(0, visiveis), xTexto, 68f, 438f - xTexto, 43f, Gfx.TXT, Cores.BRANCO);
        if (visiveis >= l.texto.length() && ((int) (t * 3f)) % 2 == 0) {
            g.texto("ENTER >", 396f, 20f, Gfx.TXT, Cores.OURO);
        }
    }
}