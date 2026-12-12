package br.edu.ifce.infinitesprint;

class TelaMenu extends TelaBase {

    TelaMenu(Sessao jogo) {
        super(jogo);
        vidro(180, 140, 280, 155);

        stage.addActor(new RotuloPixel(jogo, "MENU PRINCIPAL", 5, Sessao.COR_OURO, 0, 34, Sessao.LARGURA));
        stage.addActor(new BotaoPixel(jogo, "INICIAR JOGO", Sessao.COR_TURQUESA, 200, 156, 240, 52, this::iniciarJogo));
        stage.addActor(new BotaoPixel(jogo, "OPÇÕES", Sessao.COR_AZUL, 200, 224, 240, 52,
                () -> jogo.setScreen(jogo.telaOpcoes)));
    }

    private void iniciarJogo() {
        jogo.iniciarJogo();
    }
}