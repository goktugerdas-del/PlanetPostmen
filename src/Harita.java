class Harita {
    private int genislik;
    private int yukseklik;
    private int baslangicEnerjisi;
    private Zemin[][] zeminler;
    private Robot[] robotlar = new Robot[Sabitler.MAX_ROBOT + 1];
    Harita(int genislik, int yukseklik, int baslangicEnerjisi, Zemin[][] zeminler) {
        this.genislik = genislik;
        this.yukseklik = yukseklik;
        this.baslangicEnerjisi = baslangicEnerjisi;
        this.zeminler = zeminler;
    }
    int getGenislik() {
        return genislik;
    }
    int getYukseklik() {
        return yukseklik;
    }
    int getBaslangicEnerjisi() {
        return baslangicEnerjisi;
    }
    Zemin zeminAl(int x, int y) {
        return zeminler[y][x];
    }
    Robot robotAl(int no) {
        return robotlar[no];
    }
    void robotEkle(Robot r) {
        robotlar[r.getNo()] = r;
    }
    boolean icindeMi(int x, int y) {
        return x >= 0 && x < genislik && y >= 0 && y < yukseklik;
    }
    boolean robotVarMi(int x, int y) {
        for (int i = 1; i <= Sabitler.MAX_ROBOT; i++) {
            Robot r = robotlar[i];
            if (r != null && r.haritadaMi() && r.getX() == x && r.getY() == y) {
                return true;
            }
        }
        return false;
    }
    int robotSayisi() {
        int sayi = 0;
        for (int i = 1; i <= Sabitler.MAX_ROBOT; i++) {
            if (robotlar[i] != null) {
                sayi++;
            }
        }
        return sayi;
    }
    int teslimSayisi() {
        int sayi = 0;
        for (int i = 1; i <= Sabitler.MAX_ROBOT; i++) {
            if (robotlar[i] != null && robotlar[i].getDurum().equals("TESLIM")) {
                sayi++;
            }
        }
        return sayi;
    }
    int toplamEnerji() {
        int toplam = 0;
        for (int i = 1; i <= Sabitler.MAX_ROBOT; i++) {
            if (robotlar[i] != null) {
                toplam = toplam + robotlar[i].getEnerji();
            }
        }
        return toplam;
    }
}
