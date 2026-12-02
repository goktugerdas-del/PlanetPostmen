import java.awt.Color;
class MetanGolu extends Zemin {

    @Override
    char sembol() {
        return '~';
    }

    @Override
    boolean inilebilirMi() {
        return false;
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (r.getGovde().ucabilir()) {
            return odeVeGir(r, Sabitler.GOL_UCAN_MALIYET, hx, hy);
        }
        return false;
    }

    @Override
    Color renk() {
        return new Color(80, 170, 200);
    }

    @Override
    String isim() {
        return "Metan gölü";
    }
}
