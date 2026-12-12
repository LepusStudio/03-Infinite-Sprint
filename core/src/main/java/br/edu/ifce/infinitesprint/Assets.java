package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Disposable;

public class Assets implements Disposable {
    public static final int CEL_W = 40;
    public static final int CEL_H = 48;

    public final Texture salaFisica;
    public final Texture salaInformatica;
    public final Texture corredor;
    public final Texture florestaFundo;
    public final Texture florestaChao;

    private final int n = Personagem.values().length;
    private final Texture[] atlas = new Texture[n];
    private final TextureRegion[][][] quadros = new TextureRegion[n][][];
    private final TextureRegion[] costasSentado = new TextureRegion[n];
    private final Texture[] texProf = new Texture[2];
    private final TextureRegion[][] quadrosProf = new TextureRegion[2][];
    private final TextureRegion[] cabecaProf = new TextureRegion[2];

    public Assets() {
        salaFisica = Desenhos.sala(false);
        salaInformatica = Desenhos.sala(true);
        corredor = Desenhos.corredor();
        florestaFundo = Desenhos.florestaFundo();
        florestaChao = Desenhos.florestaChao();

        for (Personagem p : Personagem.values()) {
            int i = p.ordinal();
            atlas[i] = Desenhos.folha(p.pixels(), p.cores(), 5);
            quadros[i] = TextureRegion.split(atlas[i], CEL_W, CEL_H);
            TextureRegion base = temLinha2(p) ? quadros[i][1][0] : quadros[i][0][0];
            costasSentado[i] = new TextureRegion(base, 0, 0, CEL_W, 34);
        }
        for (int i = 0; i < 2; i++) {
            texProf[i] = i == 0 ? Desenhos.folha(SpritesDados.JESSYCA, SpritesDados.COR_JESSYCA, 6)
                    : Desenhos.folha(SpritesDados.ROGER, SpritesDados.COR_ROGER, 6);
            quadrosProf[i] = TextureRegion.split(texProf[i], CEL_W, CEL_H)[0];
            cabecaProf[i] = new TextureRegion(quadrosProf[i][0], 4, i == 0 ? 2 : 6, 32, 26);
        }
    }

    public boolean temLinha2(Personagem p) {
        return quadros[p.ordinal()].length > 1;
    }

    public TextureRegion quadro(Personagem p, int linha, int coluna) {
        return quadros[p.ordinal()][linha][coluna];
    }

    public TextureRegion costasSentado(Personagem p) {
        return costasSentado[p.ordinal()];
    }

    public TextureRegion professor(int tipo, int quadro) {
        return quadrosProf[tipo][quadro % quadrosProf[tipo].length];
    }

    public TextureRegion cabecaProfessor(int tipo) {
        return cabecaProf[tipo];
    }

    @Override
    public void dispose() {
        salaFisica.dispose();
        salaInformatica.dispose();
        corredor.dispose();
        florestaFundo.dispose();
        florestaChao.dispose();
        for (Texture t : atlas) t.dispose();
        for (Texture t : texProf) t.dispose();
    }
}