package br.edu.ifce.infinitesprint;

public enum Personagem {
    ALUNA1("Aluna 1"),
    ALUNO1("Aluno 1"),
    ALUNA2("Aluna 2"),
    ALUNO2("Aluno 2");

    String[] pixels() {
        return new String[][] {SpritesDados.ALUNA1, SpritesDados.ALUNO1, SpritesDados.ALUNA2, SpritesDados.ALUNO2}[ordinal()];
    }

    int[] cores() {
        return new int[][] {SpritesDados.COR_ALUNA1, SpritesDados.COR_ALUNO1, SpritesDados.COR_ALUNA2, SpritesDados.COR_ALUNO2}[ordinal()];
    }

    public final String nome;

    Personagem(String nome) {
        this.nome = nome;
    }

    public static Personagem deAvatarId(String id) {
        if (id != null) {
            String limpo = id.trim();
            for (Personagem p : values()) {
                if (p.name().equalsIgnoreCase(limpo)) return p;
            }
            if (limpo.equals("2")) return ALUNO1;
        }
        return ALUNA1;
    }
}