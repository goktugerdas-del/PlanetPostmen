import java.util.ArrayList;

class Robot {
    private int no;
    private Govde govde;
    private int x;
    private int y;
    private int yon;

    private static final int DOGU = 0;
    private static final int GUNEY = 1;
    private static final int BATI = 2;
    private static final int KUZEY = 3;
    private static final int YON_SAYISI = 4;
    private int enerji;
    private String durum;
    private ArrayList<Integer> yolX = new ArrayList<Integer>();
    private ArrayList<Integer> yolY = new ArrayList<Integer>();

    Robot(int no, Govde govde, int x, int y, int enerji) {
        this.no = no;
        this.govde = govde;
        this.x = x;
        this.y = y;
        this.enerji = enerji;
        this.yon = DOGU;
        this.durum = "AKTIF";
        yolX.add(x);
        yolY.add(y);
    }
    int getNo() {
        return no;
    }
    Govde getGovde() {
        return govde;
    }
    int getX() {
        return x;
    }
    int getY() {
        return y;
    }
    int getEnerji() {
        return enerji;
    }
    String getDurum() {
        return durum;
    }

    int adimX() {
        if (yon == DOGU) {
            return 1;
        }
        if (yon == BATI) {
            return -1;
        }
        return 0;
    }
    int adimY() {
        if (yon == GUNEY) {
            return 1;
        }
        if (yon == KUZEY) {
            return -1;
        }
        return 0;
    }
        String yonHarfi() {
        if (yon == DOGU) {
            return "E";
        }
        if (yon == GUNEY) {
            return "S";
        }
        if (yon == BATI) {
            return "W";
        }
        return "N";
    }
    boolean aktifMi() {
        return durum.equals("AKTIF");
    }
    boolean haritadaMi() {
        return !durum.equals("TESLIM");
    }
    boolean enerjiHarca(int miktar) {
        if (enerji < miktar) {
            durum = "ENERJISIZ";
            return false;
        }
        enerji = enerji - miktar;
        return true;
    }
    void git(int yeniX, int yeniY) {
        x = yeniX;
        y = yeniY;
        yolX.add(yeniX);
        yolY.add(yeniY);
    }
    int yolUzunlugu() {
        return yolX.size();
    }
    int yolunX(int i) {
        return yolX.get(i);
    }
    int yolunY(int i) {
        return yolY.get(i);
    }

    void sagaDon() {
        yon = yon + 1;
        if (yon == YON_SAYISI) {
            yon = DOGU;
        }
    }
    void solaDon() {
        yon = yon - 1;
        if (yon < DOGU) {
            yon = KUZEY;
        }
    }
    void teslimEt() {
        durum = "TESLIM";
    }
    String satir() {
        return "ROBOT " + no + " " + govde.ad() + " KONUM " + x + " " + y
                + " YON " + yonHarfi() + " ENERJI " + enerji + " DURUM " + durum;
    }
}
