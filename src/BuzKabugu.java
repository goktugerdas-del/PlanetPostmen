import java.awt.Color;
class BuzKabugu extends Zemin {
    @Override
    char sembol() {
        return 'I';
    }
    @Override
    boolean kayganMi() {
        return true;
    }
    @Override
    boolean adimAt(Robot r, Harita h, int hx, int hy) {
        if (r.getGovde().ucabilir()) {
            return odeVeGir(r, Sabitler.BUZ_UCAN_MALIYET, hx, hy);
        }

        if (r.getGovde().kayabilir()) {
            if (odeVeGir(r, Sabitler.BUZ_KAYMA_MALIYET, hx, hy) == false) {
                return false;
            }
            boolean kayiyor = true;
            while (kayiyor) {
                int sx = r.getX() + r.adimX();
                int sy = r.getY() + r.adimY();
                if (h.icindeMi(sx, sy) && !h.robotVarMi(sx, sy) && h.zeminAl(sx, sy).kayganMi()) {
                    r.git(sx, sy);
                } else {
                    kayiyor = false;
                }
            }
            return true;
        }
        return odeVeGir(r, Sabitler.BUZ_MALIYET, hx, hy);
    }
    @Override
    Color renk() {
        return new Color(200, 235, 250);
    }
    @Override
    String isim() {
        return "Buz kabuğu";
    }
}
