import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

class HaritaPaneli extends JPanel {
    static final int KARE = 48;
    static final int BOSLUK = 30;
    static final int ACIKLAMA_SATIRI = 22;
    static final int ACIKLAMA_SUTUNU = 230;

    static final Color[] ROBOT_RENKLERI = {
        Color.BLACK,
        new Color(220, 60, 60),
        new Color(60, 110, 220),
        new Color(40, 160, 80),
        new Color(160, 80, 200),
        new Color(230, 140, 30),
        new Color(30, 170, 170),
        new Color(200, 70, 150),
        new Color(120, 90, 60),
        new Color(90, 90, 160)
    };

    private Harita harita;

    HaritaPaneli(Harita harita) {
        this.harita = harita;
        setBackground(Color.WHITE);
    }

    void setHarita(Harita harita) {
        this.harita = harita;
    }

    private int aciklamaSatirSayisi() {
        return (Main.zeminler.length + 1) / 2;
    }

    @Override
    public Dimension getPreferredSize() {
        int genislik = BOSLUK + harita.getGenislik() * KARE + BOSLUK;
        if (genislik < BOSLUK + 2 * ACIKLAMA_SUTUNU) {
            genislik = BOSLUK + 2 * ACIKLAMA_SUTUNU;
        }
        int yukseklik = BOSLUK + harita.getYukseklik() * KARE + BOSLUK
                + aciklamaSatirSayisi() * ACIKLAMA_SATIRI;
        return new Dimension(genislik, yukseklik);
    }

    private int ortaX(int x) {
        return BOSLUK + x * KARE + KARE / 2;
    }

    private int ortaY(int y) {
        return BOSLUK + y * KARE + KARE / 2;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Font kucukYazi = new Font("SansSerif", Font.PLAIN, 12);
        Font kalinYazi = new Font("SansSerif", Font.BOLD, 15);

        g.setFont(kucukYazi);
        g.setColor(Color.GRAY);
        for (int x = 0; x < harita.getGenislik(); x++) {
            g.drawString("" + x, ortaX(x) - 4, BOSLUK - 8);
        }
        for (int y = 0; y < harita.getYukseklik(); y++) {
            g.drawString("" + y, 10, ortaY(y) + 4);
        }

        for (int y = 0; y < harita.getYukseklik(); y++) {
            for (int x = 0; x < harita.getGenislik(); x++) {
                Zemin zemin = harita.zeminAl(x, y);
                int px = BOSLUK + x * KARE;
                int py = BOSLUK + y * KARE;

                g.setColor(zemin.renk());
                g.fillRect(px, py, KARE, KARE);

                g.setColor(new Color(170, 170, 170));
                g.drawRect(px, py, KARE, KARE);

                if (zemin.sembol() != '.') {
                    g.setColor(Color.WHITE);
                    g.drawString("" + zemin.sembol(), px + 5, py + 15);
                    g.setColor(Color.BLACK);
                    g.drawString("" + zemin.sembol(), px + 4, py + 14);
                }
            }
        }

        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            Robot r = harita.robotAl(no);
            if (r == null) {
                continue;
            }
            int kayma = (no - 5) * 2;
            g.setColor(ROBOT_RENKLERI[no]);
            for (int i = 1; i < r.yolUzunlugu(); i++) {
                int x1 = ortaX(r.yolunX(i - 1)) + kayma;
                int y1 = ortaY(r.yolunY(i - 1)) + kayma;
                int x2 = ortaX(r.yolunX(i)) + kayma;
                int y2 = ortaY(r.yolunY(i)) + kayma;
                for (int k = -1; k <= 1; k++) {
                    g.drawLine(x1 + k, y1 + k, x2 + k, y2 + k);
                }
            }
            g.fillRect(ortaX(r.yolunX(0)) + kayma - 4, ortaY(r.yolunY(0)) + kayma - 4, 8, 8);
        }

        int yaricap = KARE / 2 - 7;
        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            Robot r = harita.robotAl(no);
            if (r == null) {
                continue;
            }
            int mx = ortaX(r.getX());
            int my = ortaY(r.getY());

            if (r.haritadaMi() == false) {
                g.setColor(Color.WHITE);
                g.fillOval(mx - 11, my - 11, 22, 22);
                g.setColor(ROBOT_RENKLERI[no]);
                g.drawOval(mx - 11, my - 11, 22, 22);
                g.drawOval(mx - 10, my - 10, 20, 20);
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString("" + no, mx - 3, my + 4);
                g.setFont(kucukYazi);
                continue;
            }

            if (r.aktifMi()) {
                g.setColor(ROBOT_RENKLERI[no]);
            } else {
                g.setColor(Color.GRAY);
            }
            g.fillOval(mx - yaricap, my - yaricap, yaricap * 2, yaricap * 2);
            g.setColor(Color.BLACK);
            g.drawOval(mx - yaricap, my - yaricap, yaricap * 2, yaricap * 2);

            int nx = mx + r.adimX() * yaricap;
            int ny = my + r.adimY() * yaricap;
            g.fillOval(nx - 5, ny - 5, 10, 10);

            g.setColor(Color.WHITE);
            g.setFont(kalinYazi);
            g.drawString("" + no, mx - 4, my + 5);
            g.setFont(kucukYazi);
        }

        int satirSayisi = aciklamaSatirSayisi();
        int ustY = BOSLUK + harita.getYukseklik() * KARE + 18;
        for (int i = 0; i < Main.zeminler.length; i++) {
            Zemin zemin = Main.zeminler[i];
            int sutun = i / satirSayisi;
            int satir = i % satirSayisi;
            int ax = BOSLUK + sutun * ACIKLAMA_SUTUNU;
            int ay = ustY + satir * ACIKLAMA_SATIRI;

            g.setColor(zemin.renk());
            g.fillRect(ax, ay, 16, 16);
            g.setColor(Color.GRAY);
            g.drawRect(ax, ay, 16, 16);
            g.setColor(Color.BLACK);
            g.drawString(zemin.sembol() + "   " + zemin.isim(), ax + 26, ay + 13);
        }
    }
}
