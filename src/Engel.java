import java.awt.Color;

class Engel extends Zemin {

    @Override
    char sembol() {
        return 'X';
    }

    @Override
    boolean inilebilirMi() {
        return false;
    }

    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        return false;
    }

    @Override
    Color renk() {
        return new Color(50, 50, 50);
    }

    @Override
    String isim() {
        return "Engel";
    }
}
