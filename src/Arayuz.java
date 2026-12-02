import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

class Arayuz extends JFrame implements ActionListener {
    static final int OYNATMA_ARALIGI = 700;

    private String haritaDosyasi;
    private String komutDosyasi;

    private Harita harita;
    private ArrayList<Komut> komutlar;
    private int siradaki;

    private HaritaPaneli haritaPaneli;
    private DurumPaneli durumPaneli;

    private JButton basaDugmesi;
    private JButton geriDugmesi;
    private JButton oynatDugmesi;
    private JButton ileriDugmesi;
    private JButton sonaDugmesi;

    private Timer zamanlayici;

    Arayuz(String haritaDosyasi, String komutDosyasi) throws DosyaHatasi, IOException {
        this.haritaDosyasi = haritaDosyasi;
        this.komutDosyasi = komutDosyasi;

        harita = Main.haritaOku(haritaDosyasi);
        komutlar = Main.komutOku(komutDosyasi);
        siradaki = 0;

        setTitle("Gezegen Postacıları");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        haritaPaneli = new HaritaPaneli(harita);
        add(haritaPaneli, BorderLayout.CENTER);

        durumPaneli = new DurumPaneli(harita, komutlar, siradaki);
        add(durumPaneli, BorderLayout.EAST);

        basaDugmesi = new JButton("|<  Başa");
        geriDugmesi = new JButton("<  Geri");
        oynatDugmesi = new JButton("Oynat");
        ileriDugmesi = new JButton("İleri  >");
        sonaDugmesi = new JButton("Sona  >|");

        basaDugmesi.addActionListener(this);
        geriDugmesi.addActionListener(this);
        oynatDugmesi.addActionListener(this);
        ileriDugmesi.addActionListener(this);
        sonaDugmesi.addActionListener(this);

        JPanel dugmeler = new JPanel();
        dugmeler.add(basaDugmesi);
        dugmeler.add(geriDugmesi);
        dugmeler.add(oynatDugmesi);
        dugmeler.add(ileriDugmesi);
        dugmeler.add(sonaDugmesi);
        add(dugmeler, BorderLayout.SOUTH);

        zamanlayici = new Timer(OYNATMA_ARALIGI, this);

        ekraniGuncelle();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ileriDugmesi) {
            birKomutIlerle();
        } else if (e.getSource() == geriDugmesi) {
            durumaGit(siradaki - 1);
        } else if (e.getSource() == basaDugmesi) {
            oynatmayiDurdur();
            durumaGit(0);
        } else if (e.getSource() == sonaDugmesi) {
            oynatmayiDurdur();
            while (siradaki < komutlar.size()) {
                birKomutIlerle();
            }
        } else if (e.getSource() == oynatDugmesi) {
            if (zamanlayici.isRunning()) {
                oynatmayiDurdur();
            } else {
                if (siradaki >= komutlar.size()) {
                    durumaGit(0);
                }
                zamanlayici.start();
                oynatDugmesi.setText("Durdur");
            }
        } else if (e.getSource() == zamanlayici) {
            birKomutIlerle();
            if (siradaki >= komutlar.size()) {
                oynatmayiDurdur();
            }
        }

        ekraniGuncelle();
    }

    private void birKomutIlerle() {
        if (siradaki < komutlar.size()) {
            Main.komutUygula(harita, komutlar.get(siradaki));
            siradaki++;
        }
    }

    private void durumaGit(int hedef) {
        try {
            harita = Main.haritaOku(haritaDosyasi);
            komutlar = Main.komutOku(komutDosyasi);
        } catch (DosyaHatasi hata) {
            oynatmayiDurdur();
            JOptionPane.showMessageDialog(this, hata.getMessage());
            return;
        } catch (IOException hata) {
            oynatmayiDurdur();
            JOptionPane.showMessageDialog(this, "HATA: dosya okunamadi: " + hata.getMessage());
            return;
        }

        if (hedef < 0) {
            hedef = 0;
        }
        siradaki = 0;
        while (siradaki < hedef && siradaki < komutlar.size()) {
            birKomutIlerle();
        }
    }

    private void oynatmayiDurdur() {
        zamanlayici.stop();
        oynatDugmesi.setText("Oynat");
    }

    private void ekraniGuncelle() {
        haritaPaneli.setHarita(harita);
        durumPaneli.guncelle(harita, komutlar, siradaki);

        boolean bastaDegil = siradaki > 0;
        boolean sondaDegil = siradaki < komutlar.size();
        basaDugmesi.setEnabled(bastaDegil);
        geriDugmesi.setEnabled(bastaDegil);
        ileriDugmesi.setEnabled(sondaDegil);
        sonaDugmesi.setEnabled(sondaDegil);

        repaint();
    }
}
