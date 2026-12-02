import java.awt.Color;
class TeslimRampasi extends Zemin {

    @Override
    char sembol() {
        return 'H';
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (odeVeGir(r, Sabitler.RAMPA_MALIYET, hx, hy)) {
            r.teslimEt();
        }
        return false;
    }

    @Override
    void inildi(Robot r) {
        r.teslimEt();
    }

    @Override
    Color renk() {
        return new Color(120, 200, 120);
    }

    @Override
    String isim() {
        return "Teslim rampası";
    }
}
