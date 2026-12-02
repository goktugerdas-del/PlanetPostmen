class Ileri extends Komut {
    private int adim;
    Ileri(int adim) {

        this.adim = adim;
    }
    @Override
    void uygula(Robot r, Harita h) {
        for (int i = 0; i < adim; i++) {
            if (r.aktifMi() == false) {
                return;
            }
            int hx = r.getX() + r.adimX();
            int hy = r.getY() + r.adimY();

            if (h.icindeMi(hx, hy) == false) {
                return;
            }
            if (h.robotVarMi(hx, hy)) {
                return;
            }
            Zemin zemin = h.zeminAl(hx, hy);
            boolean devam = zemin.adimAt(r, h, hx, hy);
            if (devam == false) {
                return;
            }
        }
    }
    @Override
    String yazi() {
        return "ILERI " + adim;
    }
}
