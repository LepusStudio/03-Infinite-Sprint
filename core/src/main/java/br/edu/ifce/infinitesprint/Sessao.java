package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.TimeUtils;

public class Sessao {

    public static final int LARGURA = 640;
    public static final int ALTURA = 400;


    public static final int PONTOS_POR_MOEDA = 10;
    public static final int BONUS_VITORIA = 100;

    private static final float PIXELS_POR_METRO = 16f;

    static final Color COR_TURQUESA = rgb(0, 168, 150);
    static final Color COR_AZUL = rgb(58, 70, 124);
    static final Color COR_CINZA = rgb(110, 110, 124);
    static final Color COR_OURO = rgb(255, 205, 60);
    static final Color COR_CONTORNO = rgb(78, 30, 24);
    static final Color COR_CREME = rgb(255, 246, 214);
    static final Color COR_BORDA_ESCURA = rgb(40, 18, 18);

    final Main main;
    public String nomeJogador = "";
    public String avatarEscolhido = Personagem.ALUNA1.name();
    boolean somAtivo = true;

    private final JogadorDAO jogadorDAO = new JogadorDAO();
    private final PartidaDAO partidaDAO = new PartidaDAO();
    JogadorSalvo jogadorAtual;

    final SpriteBatch batch;
    final Pintor pintor;
    final BitmapFont fonte;
    final Texture fundo;
    final Texture fundoBorrado;
    private Music musica;

    final TelaBase telaLogin, telaPersonalizacao, telaMenu, telaOpcoes;

    static Color rgb(int r, int g, int b) {
        return rgba(r, g, b, 255);
    }

    static Color rgba(int r, int g, int b, int a) {
        return new Color(r / 255f, g / 255f, b / 255f, a / 255f);
    }

    public Sessao(Main main) {
        this.main = main;
        this.batch = main.gfx.batch;
        this.pintor = new Pintor();
        this.fonte = new BitmapFont(Gdx.files.internal("fonte.fnt"));
        this.fundo = carregar("fundo.png");
        this.fundoBorrado = carregar("fundo_borrado.png");

        tocarMusicaFundo("musica.ogg");

        telaLogin = new TelaLogin(this);
        telaPersonalizacao = new TelaPersonalizacao(this);
        telaMenu = new TelaMenu(this);
        telaOpcoes = new TelaOpcoes(this);
    }

    void setScreen(com.badlogic.gdx.Screen tela) {
        main.setScreen(tela);
    }

    private static Texture carregar(String nome) {
        Texture t = new Texture(Gdx.files.internal(nome));
        t.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        return t;
    }

    private void tocarMusicaFundo(String nome) {
        try {
            FileHandle arquivo = Gdx.files.internal(nome);
            if (arquivo.exists()) {
                musica = Gdx.audio.newMusic(arquivo);
                musica.setLooping(true);
                musica.setVolume(0.6f);
                if (somAtivo) musica.play();
            }
        } catch (Exception e) {
            Gdx.app.log("Aviso", "Audio nao reproduzido.", e);
        }
    }

    void definirPersonagem(Personagem p) {
        main.personagem = p;
        avatarEscolhido = p.name();
    }

    void entrarJogador(String nome) {
        nomeJogador = nome;
        definirPersonagem(Personagem.ALUNA1);
        jogadorAtual = null;
        try {
            jogadorAtual = jogadorDAO.buscarOuCriar(nome, avatarEscolhido, somAtivo);
            definirPersonagem(Personagem.deAvatarId(jogadorAtual.getAvatarId()));
            definirSom(jogadorAtual.isSomAtivo());
            Gdx.app.log("Banco", "Jogador carregado de " + ConexaoBanco.caminho());
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel carregar o jogador.", e);
        }
    }

    void salvarAvatar() {
        if (jogadorAtual == null) return;
        try {
            jogadorDAO.atualizarAvatar(jogadorAtual.getId(), avatarEscolhido);
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel salvar o personagem.", e);
        }
    }

    void alternarSom() {
        definirSom(!somAtivo);
        if (jogadorAtual == null) return;
        try {
            jogadorDAO.atualizarSom(jogadorAtual.getId(), somAtivo);
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel salvar o som.", e);
        }
    }

    private void definirSom(boolean ativo) {
        somAtivo = ativo;
        if (musica == null) return;
        if (somAtivo) musica.play();
        else musica.pause();
    }

    void reiniciarMusica() {
        if (musica == null) return;
        musica.stop();
        if (somAtivo) musica.play();
    }

    void iniciarJogo() {
        main.novaPartida();
        main.irPara(new ControlesScreen(main));
    }

    public int calcularPontuacao(int moedas) {
        return moedas * PONTOS_POR_MOEDA + BONUS_VITORIA;
    }

    public int getRecorde() {
        return jogadorAtual == null ? 0 : jogadorAtual.getRecordePontuacao();
    }

    boolean salvarPartidaVencida() {
        if (jogadorAtual == null) return false;
        int moedas = main.moedas.getTotal();
        int metros = Math.round(main.distanciaPx / PIXELS_POR_METRO);
        int segundos = (int) ((TimeUtils.millis() - main.inicioPartidaMs) / 1000L);
        try {
            partidaDAO.salvarPartida(new Partida(jogadorAtual.getId(), avatarEscolhido,
                    calcularPontuacao(moedas), metros, moedas, segundos));
            jogadorAtual = jogadorDAO.buscarPorId(jogadorAtual.getId());
            return true;
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel salvar a partida.", e);
            return false;
        }
    }

    public void dispose() {
        telaLogin.dispose();
        telaPersonalizacao.dispose();
        telaMenu.dispose();
        telaOpcoes.dispose();
        if (musica != null) musica.dispose();
        fundo.dispose();
        fundoBorrado.dispose();
        fonte.dispose();
        pintor.dispose();
    }
}