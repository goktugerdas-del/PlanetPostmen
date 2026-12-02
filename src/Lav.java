import java.awt.Color;
class Lav extends Zemin {

    @Override
    char sembol() {
        return 'L';
    }

    @Override
    boolean inilebilirMi() {
        return false;
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (r.getGovde().ucabilir()) {
            return odeVeGir(r, Sabitler.LAV_UCAN_MALIYET, hx, hy);
        }
        return false;
    }
    @Override
    Color renk() {
        return new Color(230, 90, 40);
    }

    @Override
    String isim() {
        return "Lav (kendi zeminimiz)";
    }
}
