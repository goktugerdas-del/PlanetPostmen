import java.awt.Color;
abstract class Zemin {
    abstract char sembol();
    abstract Color renk();
    abstract String isim();
    abstract boolean adimAt(Robot r, Harita h, int hx, int hy);
    boolean inilebilirMi() {
        return true;
    }
    boolean kayganMi() {
        return false;
    }
    void inildi(Robot r) {
    }
    boolean odeVeGir(Robot r, int maliyet, int hx, int hy) {
        if (r.enerjiHarca(maliyet) == false) {
            return false;
        }
        r.git(hx, hy);
        return true;
    }
}
