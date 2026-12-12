package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.*;

final class Desenhos {
    private static Pixmap p;

    private static void novo(int w, int h) {
        p = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        p.setBlending(Pixmap.Blending.None);
    }

    private static Texture fim() {
        Texture t = new Texture(p);
        t.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        p.dispose();
        return t;
    }

    private static void r(int x, int y, int w, int h, int cor) {
        p.setColor((cor << 8) | 0xff);
        p.fillRectangle(x, y, w, h);
    }

    private static void caixa(int x, int y, int w, int h, int cor) {
        r(x, y, w, h, 0x2a2030);
        r(x + 1, y + 1, w - 2, h - 2, cor);
    }

    private static void bola(int x, int y, int raio, int cor) {
        p.setColor((cor << 8) | 0xff);
        p.fillCircle(x, y, raio);
    }

    static Texture sala(boolean informatica) {
        novo(256, 256);
        r(0, 0, 256, 64, 0xfde3d0);
        r(0, 64, 256, 16, 0xe08a70);
        r(0, 64, 256, 5, 0xb04a38);
        r(0, 80, 256, 176, 0xfcd5c3);
        for (int i = 0; i < 256; i += 32) {
            r(i, 80, 1, 176, 0xf0a488);
            r(0, 80 + i, 256, 1, 0xf0a488);
        }
        bola(24, 24, 10, 0x8a3a18);
        bola(24, 24, 7, 0xf5f5f5);
        r(24, 19, 1, 6, 0x000000);
        r(24, 24, 3, 1, 0x000000);
        caixa(45, 12, 119, 42, 0xc9d5e8);
        caixa(177, 16, 47, 32, 0xffe0bc);
        caixa(184, 21, 12, 13, 0xf5f5f5);
        caixa(200, 23, 15, 9, 0xf5f5f5);
        caixa(65, 64, 63, 34, 0xf0c49a);
        r(78, 66, 10, 12, 0xf5f5f5);
        r(108, 66, 10, 11, 0xc03030);
        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 4; c++) {
                int x = 16 + c * 64, y = 96 + l * 48;
                caixa(x, y, 32, 22, 0xf0c49a);
                if (informatica) {
                    caixa(x + 4, y - 4, 24, 16, 0x28322f);
                    caixa(x + 4, y + 11, 24, 6, 0xaab8b8);
                }
                caixa(x + 4, y + 17, 24, 16, 0x944c2a);
                r(x + 4, y + 33, 2, 5, 0x30303c);
                r(x + 26, y + 33, 2, 5, 0x30303c);
            }
        }
        return fim();
    }

    static Texture corredor() {
        novo(1536, 256);
        r(0, 0, 1536, 40, 0x373737);
        r(0, 40, 1536, 24, 0xa4655a);
        r(0, 64, 1536, 8, 0xd98b74);
        r(0, 72, 1536, 80, 0xfde1cd);
        r(0, 152, 1536, 32, 0xee553d);
        for (int x = 0; x < 1536; x += 16) {
            for (int l = 0; l < 2; l++) {
                r(x, 184 + l * 12, 16, 12, ((x / 16 + l) & 1) == 0 ? 0x9c5940 : 0xfdeee6);
            }
        }
        r(0, 208, 1536, 48, 0x373737);
        for (int b = 0; b < 1536; b += 384) {
            caixa(b + 104, 48, 24, 13, 0xb0988c);
            r(b + 108, 56, 16, 3, 0xfff0b0);
            caixa(b + 16, 88, 64, 96, 0xd05848);
            caixa(b + 21, 93, 54, 91, 0xf8c2a4);
            r(b + 64, 134, 6, 10, 0x607880);
            caixa(b + 96, 104, 24, 28, 0xe4e4f0);
            caixa(b + 136, 96, 56, 32, 0x8c4020);
            caixa(b + 142, 102, 10, 14, 0xf0f0f0);
            caixa(b + 156, 104, 11, 12, 0xd8d8d8);
            caixa(b + 171, 102, 16, 19, 0xc0a060);
            caixa(b + 192, 144, 32, 40, 0xc6c8d2);
            caixa(b + 193, 137, 30, 14, 0x9098b8);
            caixa(b + 240, 96, 40, 88, 0x8898b0);
            caixa(b + 243, 100, 34, 39, 0xb4c0c4);
            caixa(b + 243, 142, 34, 39, 0xb4c0c4);
            r(b + 266, 122, 5, 6, 0xf0b020);
            r(b + 266, 164, 5, 6, 0xf0b020);
            caixa(b + 296, 144, 32, 14, 0x703038);
            caixa(b + 299, 156, 26, 28, 0xd89078);
            caixa(b + 336, 96, 40, 48, 0x0050c0);
            r(b + 339, 100, 34, 29, 0xcac8e4);
            r(b + 339, 133, 18, 3, 0xe04040);
            r(b + 361, 133, 11, 3, 0x109020);
        }
        return fim();
    }

    private static void nuvem(int x, int y) {
        bola(x, y, 7, 0xffffff);
        bola(x + 9, y - 4, 9, 0xffffff);
        bola(x + 19, y, 6, 0xffffff);
    }

    private static void arvore(int x, int y) {
        r(x - 4, y + 12, 8, 32, 0x6c2c28);
        bola(x, y, 17, 0x1c5c48);
        bola(x - 7, y + 8, 12, 0x2c7c58);
        bola(x + 8, y + 7, 12, 0x2c7c58);
        bola(x - 1, y - 5, 11, 0x38946a);
        r(x - 8, y - 4, 2, 2, 0xd8f0d8);
        r(x + 7, y + 3, 2, 2, 0xd8f0d8);
    }

    static Texture florestaFundo() {
        novo(212, 124);
        r(0, 0, 212, 124, 0x5ccaf8);
        nuvem(14, 20);
        nuvem(118, 28);
        p.setColor(0x34849cff);
        p.fillTriangle(0, 70, 45, 30, 100, 70);
        p.fillTriangle(60, 70, 150, 36, 212, 70);
        r(0, 70, 212, 54, 0x34849c);
        r(0, 104, 212, 20, 0x58d088);
        for (int x = 0; x <= 212; x += 53) arvore(x, 60);
        for (int x = 26; x < 212; x += 53) {
            arvore(x, 80);
            bola(x + 26, 118, 9, 0x2c7c58);
            bola(x - 27, 118, 9, 0x2c7c58);
        }
        return fim();
    }

    static Texture florestaChao() {
        novo(212, 44);
        r(0, 0, 212, 44, 0xfdd7ac);
        r(0, 0, 212, 2, 0x58d088);
        r(0, 24, 212, 12, 0xfdb978);
        r(0, 36, 212, 8, 0x58d088);
        for (int x = 14; x < 212; x += 42) r(x, 39, 4, 2, 0x2c7c58);
        return fim();
    }

    static Texture folha(String[] quadros, int[] cores, int colunas) {
        novo(colunas * 40, (quadros.length + colunas - 1) / colunas * 48);
        for (int q = 0; q < quadros.length; q++) {
            for (int i = 0; i < 40 * 48; i++) {
                char c = quadros[q].charAt(i);
                if (c == '.') continue;
                p.drawPixel(q % colunas * 40 + i % 40, q / colunas * 48 + i / 40,
                        cores[SpritesDados.CHAVES.indexOf(c)]);
            }
        }
        return fim();
    }
}