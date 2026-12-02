import java.awt.Color;
class KraterliKaya extends Zemin {
    @Override
    char sembol() {
        return 'K';
    }
    @Override
    boolean inilebilirMi() {
        return false;
    }
    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (r.getGovde().ucabilir()) {
            return odeVeGir(r, Sabitler.KAYA_UCAN_MALIYET, hx, hy);
        }

        if (r.getGovde().atlayabilir()) {
            int inisX = hx + r.adimX();
            int inisY = hy + r.adimY();

            if (h.icindeMi(inisX, inisY) == false) {
                return false;
                 }
            if (h.robotVarMi(inisX, inisY)) {
                return false;
            }
            Zemin inisZemini = h.zeminAl(inisX, inisY);
            if (inisZemini.inilebilirMi() == false) {
                return false;
            }
            if (odeVeGir(r, Sabitler.KAYA_ATLAMA_MALIYET, inisX, inisY) == false) {
                return false;
            }
            inisZemini.inildi(r);
            return true;
        }
        return odeVeGir(r, Sabitler.KAYA_MALIYET, hx, hy);
    }
    @Override
    Color renk() {
        return new Color(140, 140, 140);
    }
    @Override
    String isim() {
        return "Kraterli kaya";
    }
}
