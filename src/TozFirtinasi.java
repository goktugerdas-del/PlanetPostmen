import java.awt.Color;

class TozFirtinasi extends Zemin {
    @Override
    char sembol() {
        return 'T';
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (r.getGovde().ucabilir()) {
            r.enerjiHarca(Sabitler.TOZ_UCAN_MALIYET);
            return false;
        }
        return odeVeGir(r, Sabitler.TOZ_MALIYET, hx, hy);
    }

    @Override
    Color renk() {
        return new Color(214, 170, 110);
    }

    @Override
    String isim() {
        return "Toz fırtınası";
    }
}
