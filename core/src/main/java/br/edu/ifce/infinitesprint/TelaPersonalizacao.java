package br.edu.ifce.infinitesprint;

class TelaPersonalizacao extends TelaBase {

    private final Personagem[] opcoes = Personagem.values();
    private final CartaoPersonagem[] cartoes = new CartaoPersonagem[opcoes.length];

    TelaPersonalizacao(Sessao jogo) {
        super(jogo);
        stage.addActor(new RotuloPixel(jogo, "SELECIONE SEU PERSONAGEM", 3, Sessao.COR_OURO, 0, 22, Sessao.LARGURA));

        final int cw = 135, ch = 215, y = 90;
        for (int i = 0; i < opcoes.length; i++) {
            final int idx = i;
            final int x = 30 + i * 155;
            vidro(x, y, cw, ch);
            cartoes[i] = new CartaoPersonagem(jogo, jogo.main.gfx.assets.quadro(opcoes[i], 0, 0), 3,
                    opcoes[i].nome.toUpperCase(), x, y, cw, ch, () -> selecionar(idx));
            stage.addActor(cartoes[i]);
        }
        selecionar(0);

        stage.addActor(new BotaoPixel(jogo, "CONTINUAR", Sessao.COR_TURQUESA, 235, 332, 170, 44,
                () -> {
                    jogo.salvarAvatar();
                    jogo.setScreen(jogo.telaMenu);
                }));
    }

    @Override
    public void show() {
        super.show();
        selecionar(jogo.main.personagem.ordinal());
    }

    private void selecionar(int idx) {
        jogo.definirPersonagem(opcoes[idx]);
        for (int j = 0; j < cartoes.length; j++) {
            if (cartoes[j] != null) cartoes[j].setSelecionado(j == idx);
        }
    }
}