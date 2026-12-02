import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;

class DurumPaneli extends JPanel {
    static final int GENISLIK = 300;
    static final int KENAR = 16;
    static final int KART = 54;
    static final int KOMUT_SATIRI = 20;
    static final int GORUNEN_KOMUT = 9;
    static final int CUBUK = 150;

    private Harita harita;
    private ArrayList<Komut> komutlar;
    private int siradaki;

    DurumPaneli(Harita harita, ArrayList<Komut> komutlar, int siradaki) {
        setBackground(new Color(245, 245, 248));
        guncelle(harita, komutlar, siradaki);
    }

    void guncelle(Harita harita, ArrayList<Komut> komutlar, int siradaki) {
        this.harita = harita;
        this.komutlar = komutlar;
        this.siradaki = siradaki;
    }

    @Override
    public Dimension getPreferredSize() {
        int yukseklik = 100 + harita.robotSayisi() * KART + 50 + GORUNEN_KOMUT * KOMUT_SATIRI + 45;
        return new Dimension(GENISLIK, yukseklik);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Font baslik = new Font("SansSerif", Font.BOLD, 14);
        Font buyuk = new Font("SansSerif", Font.BOLD, 26);
        Font normal = new Font("SansSerif", Font.PLAIN, 12);
        Font kalin = new Font("SansSerif", Font.BOLD, 12);

        int y = 26;

        g.setColor(Color.BLACK);
        g.setFont(baslik);
        g.drawString("Sonuç", KENAR, y);

        y = y + 36;
        g.setFont(buyuk);
        g.setColor(new Color(30, 140, 70));
        g.drawString(harita.teslimSayisi() + " / " + harita.robotSayisi(), KENAR, y);
        g.setColor(new Color(60, 90, 180));
        g.drawString("" + harita.toplamEnerji(), KENAR + 140, y);

        y = y + 16;
        g.setFont(normal);
        g.setColor(Color.DARK_GRAY);
        g.drawString("teslim edilen paket", KENAR, y);
        g.drawString("kalan enerji toplamı", KENAR + 140, y);

        y = y + 34;
        g.setColor(Color.BLACK);
        g.setFont(baslik);
        g.drawString("Robotlar", KENAR, y);
        y = y + 12;

        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            Robot r = harita.robotAl(no);
            if (r == null) {
                continue;
            }

            g.setColor(HaritaPaneli.ROBOT_RENKLERI[no]);
            g.fillOval(KENAR, y + 4, 26, 26);
            g.setColor(Color.WHITE);
            g.setFont(kalin);
            g.drawString("" + no, KENAR + 9, y + 22);

            g.setColor(Color.BLACK);
            g.drawString(r.getGovde().ad(), KENAR + 36, y + 14);

            if (r.getDurum().equals("TESLIM")) {
                g.setColor(new Color(30, 140, 70));
            } else if (r.getDurum().equals("ENERJISIZ")) {
                g.setColor(new Color(200, 50, 50));
            } else {
                g.setColor(Color.DARK_GRAY);
            }
            g.drawString(r.getDurum(), KENAR + 196, y + 14);

            g.setFont(normal);
            g.setColor(Color.DARK_GRAY);
            g.drawString("konum " + r.getX() + ", " + r.getY() + "   yön " + r.yonHarfi(), KENAR + 36, y + 30);

            int dolu = 0;
            if (harita.getBaslangicEnerjisi() > 0) {
                dolu = CUBUK * r.getEnerji() / harita.getBaslangicEnerjisi();
            }
            g.setColor(new Color(215, 215, 220));
            g.fillRect(KENAR + 36, y + 36, CUBUK, 7);
            g.setColor(HaritaPaneli.ROBOT_RENKLERI[no]);
            g.fillRect(KENAR + 36, y + 36, dolu, 7);
            g.setColor(Color.DARK_GRAY);
            g.drawString("enerji " + r.getEnerji(), KENAR + 196, y + 44);

            y = y + KART;
        }

        y = y + 24;
        g.setColor(Color.BLACK);
        g.setFont(baslik);
        g.drawString("Komutlar  (" + siradaki + " / " + komutlar.size() + " yapıldı)", KENAR, y);
        y = y + 10;

        int ilk = siradaki - 3;
        if (ilk > komutlar.size() - GORUNEN_KOMUT) {
            ilk = komutlar.size() - GORUNEN_KOMUT;
        }
        if (ilk < 0) {
            ilk = 0;
        }

        for (int i = ilk; i < komutlar.size() && i < ilk + GORUNEN_KOMUT; i++) {
            String yazi = (i + 1) + ".  " + komutlar.get(i).yazi();

            if (i == siradaki) {
                g.setColor(new Color(255, 225, 130));
                g.fillRect(KENAR - 4, y + 2, GENISLIK - 2 * KENAR + 8, KOMUT_SATIRI - 2);
                g.setColor(Color.BLACK);
                g.setFont(kalin);
                g.drawString(yazi + "     <- sıradaki", KENAR, y + 16);
            } else if (i < siradaki) {
                g.setColor(new Color(150, 150, 150));
                g.setFont(normal);
                g.drawString(yazi, KENAR, y + 16);
            } else {
                g.setColor(Color.BLACK);
                g.setFont(normal);
                g.drawString(yazi, KENAR, y + 16);
            }
            y = y + KOMUT_SATIRI;
        }

        if (siradaki >= komutlar.size()) {
            g.setColor(new Color(30, 140, 70));
            g.setFont(kalin);
            g.drawString("Bütün komutlar bitti.", KENAR, y + 18);
        }
    }
}
