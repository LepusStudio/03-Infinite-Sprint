package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.math.MathUtils;

public class PortaoFinalScreen extends BaseScreen {
    private enum Fase { DIGITANDO, VALIDANDO, ABRINDO, ATRAVESSANDO }

    private static final String SENHA = "2026";
    private static final String[] TECLAS = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "<", "0", "C"};
    private static final int COLUNAS = 3;
    private static final int LINHAS = 4;

    private final CenarioFloresta cenario = new CenarioFloresta();
    private final float distancia;
    private final StringBuilder digitos = new StringBuilder();

    private Fase fase = Fase.DIGITANDO;
    private int linha;
    private int coluna;
    private float t;
    private float tFase;
    private float abertura;
    private float jogadorX = Corredor.X_TELA;
    private String mensagem = "";
    private float tempoMensagem;
    private float tremor;

    public PortaoFinalScreen(Main jogo, float distancia) {
        super(jogo);
        this.distancia = distancia;
    }

    @Override
    protected void atualizar(float dt) {
        t += dt;
        if (tempoMensagem > 0f) tempoMensagem -= dt;
        if (tremor > 0f) tremor -= dt;

        switch (fase) {
            case DIGITANDO:
                navegar();
                if (Teclado.confirmar()) selecionar();
                break;
            case VALIDANDO:
                tFase += dt;
                if (tFase >= 0.6f) {
                    if (digitos.toString().equals(SENHA)) {
                        mensagem = "";
                        fase = Fase.ABRINDO;
                        tFase = 0f;
                    } else {
                        digitos.setLength(0);
                        mensagem = "SENHA INCORRETA! Tente novamente.";
                        tempoMensagem = 2.5f;
                        tremor = 0.4f;
                        fase = Fase.DIGITANDO;
                    }
                }
                break;
            case ABRINDO:
                tFase += dt;
                abertura = Math.min(1f, tFase / 1.4f);
                if (tFase >= 1.6f) fase = Fase.ATRAVESSANDO;
                break;
            case ATRAVESSANDO:
                jogadorX += 60f * dt;
                if (jogadorX > 230f && !emTransicao()) {
                    transicao(() -> jogo.irPara(new VitoriaScreen(jogo)));
                }
                break;
            default:
                break;
        }
    }

    private void navegar() {
        if (Teclado.cima()) linha = (linha + LINHAS - 1) % LINHAS;
        if (Teclado.baixo()) linha = (linha + 1) % LINHAS;
        if (Teclado.esquerda()) coluna = (coluna + COLUNAS - 1) % COLUNAS;
        if (Teclado.direita()) coluna = (coluna + 1) % COLUNAS;
    }

    private void selecionar() {
        String tecla = TECLAS[linha * COLUNAS + coluna];
        if (tecla.equals("<")) {
            if (digitos.length() > 0) digitos.setLength(digitos.length() - 1);
        } else if (tecla.equals("C")) {
            digitos.setLength(0);
        } else if (digitos.length() < SENHA.length()) {
            digitos.append(tecla);
            if (digitos.length() == SENHA.length()) {
                fase = Fase.VALIDANDO;
                tFase = 0f;
            }
        }
    }

    @Override
    protected void desenhar() {
        cenario.desenharFundo(gfx, distancia);
        CenarioFloresta.desenharPortao(gfx, CenarioFloresta.PORTAO_X_TELA, abertura);

        boolean correndo = fase == Fase.ATRAVESSANDO;
        Sprites.alunoLateral(gfx, jogo.personagem, jogadorX, CenarioFloresta.CHAO,
                correndo ? Sprites.Pose.CORRENDO : Sprites.Pose.PARADO, t);

        if (fase == Fase.DIGITANDO || fase == Fase.VALIDANDO) {
            desenharTeclado();
        }
        if (fase == Fase.ABRINDO) {
            gfx.textoCentro("SENHA CORRETA!", 228f, 246f, Gfx.TXT_G, Cores.VERDE);
        }
        Moeda.desenharIcone(gfx, 10f, 228f, t);
        gfx.texto("x " + jogo.moedas.getTotal(), 24f, 240f, Gfx.TXT_M, Cores.OURO_CLARO);
    }

    private void desenharTeclado() {
        float px = 272f + MathUtils.sin(t * 60f) * 3f * Math.max(0f, tremor);
        gfx.rect(px, 8f, 180f, 240f, Cores.CINZA_ESCURO);
        gfx.borda(px, 8f, 180f, 240f, 2f, Cores.CINZA_CLARO);
        gfx.textoCentro("PORTÃO TRANCADO", px + 90f, 242f, Gfx.TXT_M, Cores.OURO);
        gfx.textoCentro("Digite a senha de 4 dígitos", px + 90f, 224f, Gfx.TXT, Cores.BRANCO);

        for (int i = 0; i < SENHA.length(); i++) {
            float bx = px + 25f + i * 34f;
            gfx.rect(bx, 182f, 28f, 30f, Cores.PRETO);
            gfx.borda(bx, 182f, 28f, 30f, 2f, i == digitos.length() ? Cores.OURO : Cores.CINZA);
            if (i < digitos.length()) {
                gfx.textoCentro(String.valueOf(digitos.charAt(i)), bx + 14f, 208f, Gfx.TXT_G, Cores.BRANCO);
            }
        }

        for (int l = 0; l < LINHAS; l++) {
            for (int c = 0; c < COLUNAS; c++) {
                float bx = px + 18f + c * 50f;
                float by = 146f - l * 30f;
                boolean sel = l == linha && c == coluna;
                gfx.rect(bx, by, 44f, 24f, sel ? Cores.CORR_AZUL : Cores.PRETO, sel ? 1f : 0.6f);
                gfx.borda(bx, by, 44f, 24f, 2f, sel ? Cores.OURO : Cores.CINZA);
                gfx.textoCentro(TECLAS[l * COLUNAS + c], bx + 22f, by + 19f, Gfx.TXT_M, Cores.BRANCO);
            }
        }

        if (tempoMensagem > 0f) {
            gfx.textoCentro(mensagem, px + 90f, 36f, Gfx.TXT, Cores.VERMELHO);
        } else {
            gfx.textoCentro("<: apagar   C: limpar", px + 90f, 36f, Gfx.TXT, Cores.CINZA_CLARO);
        }
    }
}