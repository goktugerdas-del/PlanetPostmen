import java.awt.Color;
class DuzZemin extends Zemin {

    @Override
    char sembol() {
        return '.';
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        return odeVeGir(r, Sabitler.DUZ_MALIYET, hx, hy);
    }

    @Override
    Color renk() {
        return new Color(235, 235, 225);
    }

    @Override
    String isim() {
        return "Düz zemin";
    }
}
