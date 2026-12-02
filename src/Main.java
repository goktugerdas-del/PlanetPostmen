import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    static Govde[] govdeler = { new Paletli(), new Sicrayan(), new Havali(), new Kizakli(), new Cevik() };
    static Zemin[] zeminler = { new DuzZemin(), new TozFirtinasi(), new KraterliKaya(), new MetanGolu(),
                                new BuzKabugu(), new Engel(), new TeslimRampasi(), new Lav() };

    public static void main(String[] args) {
        String haritaDosyasi = "harita.txt";
        String komutDosyasi = "komutlar.txt";
        if (args.length == 2) {
            haritaDosyasi = args[0];
            komutDosyasi = args[1];
        } else if (args.length != 0) {
            System.out.println("Kullanim: java Main <harita.txt> <komutlar.txt>");
            return;
        }
        try {
            Harita harita = haritaOku(haritaDosyasi);
            ArrayList<Komut> komutlar = komutOku(komutDosyasi);
            calistir(harita, komutlar);
            sonucYaz(harita);

            new Arayuz(haritaDosyasi, komutDosyasi);
        } catch (DosyaHatasi e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("HATA: dosya okunamadi: " + e.getMessage());
        }
    }

    static void calistir(Harita harita, ArrayList<Komut> komutlar) {
        for (int k = 0; k < komutlar.size(); k++) {
            komutUygula(harita, komutlar.get(k));
        }
    }

    static void komutUygula(Harita harita, Komut komut) {
        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            Robot r = harita.robotAl(no);
            if (r != null && r.aktifMi()) {
                komut.uygula(r, harita);
            }
        }
    }

    static void sonucYaz(Harita harita) {
        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            Robot r = harita.robotAl(no);
            if (r != null) {
                System.out.println(r.satir());
            }
        }
        System.out.println("TESLIM " + harita.teslimSayisi());
        System.out.println("KALAN_ENERJI " + harita.toplamEnerji());
    }

    static Govde govdeBul(String ad) {
        for (int i = 0; i < govdeler.length; i++) {
            if (govdeler[i].ad().equals(ad)) {
                return govdeler[i];
            }
        }
        return null;
    }

    static Zemin zeminBul(char c) {
        for (int i = 0; i < zeminler.length; i++) {
            if (zeminler[i].sembol() == c) {
                return zeminler[i];
            }
        }
        return null;
    }

    static int sayiOku(String yazi, String dosya, int satirNo) throws DosyaHatasi {
        if (yazi.length() == 0 || yazi.length() > 9) {
            throw new DosyaHatasi(dosya, satirNo, "gecersiz sayi: " + yazi);
        }
        for (int i = 0; i < yazi.length(); i++) {
            char c = yazi.charAt(i);
            if (c < '0' || c > '9') {
                throw new DosyaHatasi(dosya, satirNo, "gecersiz sayi: " + yazi);
            }
        }
        return Integer.parseInt(yazi);
    }

    static String[] parcala(String satir) {
        satir = satir.replace('\t', ' ');
        while (satir.contains("  ")) {
            satir = satir.replace("  ", " ");
        }
        return satir.split(" ");
    }

    static ArrayList<Komut> komutOku(String dosya) throws DosyaHatasi, IOException {
        ArrayList<Komut> komutlar = new ArrayList<Komut>();
        BufferedReader okuyucu = new BufferedReader(new FileReader(dosya));
        int satirNo = 0;

        while (true) {
            String satir = okuyucu.readLine();
            if (satir == null) {
                break;
            }
            satirNo++;

            int diyez = satir.indexOf('#');
            if (diyez >= 0) {
                satir = satir.substring(0, diyez);
            }
            satir = satir.trim();
            if (satir.length() == 0) {
                continue;
            }

            String[] p = parcala(satir);

            if (p[0].equals("SAG") && p.length == 1) {
                komutlar.add(new Sag());
            } else if (p[0].equals("SOL") && p.length == 1) {
                komutlar.add(new Sol());
            } else if (p[0].equals("ILERI") && p.length == 2) {
                int n = sayiOku(p[1], dosya, satirNo);
                if (n < Sabitler.MIN_ADIM || n > Sabitler.MAX_ADIM) {
                    throw new DosyaHatasi(dosya, satirNo, "ILERI adim sayisi " + Sabitler.MIN_ADIM + "-" + Sabitler.MAX_ADIM
                            + " arasinda olmalidir: " + n);
                }
                komutlar.add(new Ileri(n));
            } else {
                throw new DosyaHatasi(dosya, satirNo, "gecersiz komut: " + satir);
            }
        }
        okuyucu.close();
        return komutlar;
    }

    static Harita haritaOku(String dosya) throws DosyaHatasi, IOException {
        int genislik = -1;
        int yukseklik = -1;
        int enerji = -1;
        Zemin[][] zeminler = null;
        boolean haritaBasladi = false;
        int okunanSatir = 0;

        Govde[] robotGovdesi = new Govde[Sabitler.MAX_ROBOT + 1];
        int[] basX = new int[Sabitler.MAX_ROBOT + 1];
        int[] basY = new int[Sabitler.MAX_ROBOT + 1];
        for (int i = 0; i <= Sabitler.MAX_ROBOT; i++) {
            basX[i] = -1;
        }

        BufferedReader okuyucu = new BufferedReader(new FileReader(dosya));
        int satirNo = 0;

        while (true) {
            String satir = okuyucu.readLine();
            if (satir == null) {
                break;
            }
            satir = satir.trim();
            satirNo++;

            if (satir.length() == 0 || satir.charAt(0) == '#') {
                continue;
            }

            if (haritaBasladi == false) {
                String[] p = parcala(satir);

                if (p[0].equals("BOYUT") && p.length == 3) {
                    if (genislik != -1) {
                        throw new DosyaHatasi(dosya, satirNo, "BOYUT ikinci kez yazilmis");
                    }
                    genislik = sayiOku(p[1], dosya, satirNo);
                    yukseklik = sayiOku(p[2], dosya, satirNo);
                    if (genislik < 1 || yukseklik < 1) {
                        throw new DosyaHatasi(dosya, satirNo, "genislik ve yukseklik en az 1 olmalidir");
                    }
                } else if (p[0].equals("ENERJI") && p.length == 2) {
                    if (enerji != -1) {
                        throw new DosyaHatasi(dosya, satirNo, "ENERJI ikinci kez yazilmis");
                    }
                    enerji = sayiOku(p[1], dosya, satirNo);
                    if (enerji < 0) {
                        throw new DosyaHatasi(dosya, satirNo, "enerji negatif olamaz");
                    }
                } else if (p[0].equals("ROBOT") && p.length == 3) {
                    int no = sayiOku(p[1], dosya, satirNo);
                    if (no < 1 || no > Sabitler.MAX_ROBOT) {
                        throw new DosyaHatasi(dosya, satirNo,
                                "robot numarasi 1-" + Sabitler.MAX_ROBOT + " arasinda olmalidir");
                    }
                    if (robotGovdesi[no] != null) {
                        throw new DosyaHatasi(dosya, satirNo, "ROBOT " + no + " ikinci kez yazilmis");
                    }
                    robotGovdesi[no] = govdeBul(p[2]);
                    if (robotGovdesi[no] == null) {
                        throw new DosyaHatasi(dosya, satirNo, "bilinmeyen govde: " + p[2]);
                    }
                } else if (p[0].equals("HARITA") && p.length == 1) {
                    if (genislik == -1 || enerji == -1) {
                        throw new DosyaHatasi(dosya, satirNo, "HARITA'dan once BOYUT ve ENERJI yazilmalidir");
                    }
                    zeminler = new Zemin[yukseklik][genislik];
                    haritaBasladi = true;
                } else {
                    throw new DosyaHatasi(dosya, satirNo, "gecersiz satir: " + satir);
                }
            } else {
                if (okunanSatir >= yukseklik) {
                    throw new DosyaHatasi(dosya, satirNo, "fazla harita satiri var");
                }
                if (satir.length() != genislik) {
                    throw new DosyaHatasi(dosya, satirNo, "harita satiri " + genislik
                            + " karakter olmalidir, " + satir.length() + " karakter var");
                }

                for (int x = 0; x < genislik; x++) {
                    char c = satir.charAt(x);

                    if (c >= '1' && c <= '9') {
                        int no = c - '0';
                        if (robotGovdesi[no] == null) {
                            throw new DosyaHatasi(dosya, satirNo, "haritada " + no + " var ama ROBOT " + no + " yazilmamis");
                        }
                        if (basX[no] != -1) {
                            throw new DosyaHatasi(dosya, satirNo, "haritada ikinci bir " + no + " var");
                        }
                        basX[no] = x;
                        basY[no] = okunanSatir;
                        zeminler[okunanSatir][x] = zeminBul('.');
                    } else {
                        Zemin z = zeminBul(c);
                        if (z == null) {
                            throw new DosyaHatasi(dosya, satirNo, "gecersiz harita karakteri: " + c);
                        }
                        zeminler[okunanSatir][x] = z;
                    }
                }
                okunanSatir++;
            }
        }
        okuyucu.close();

        if (haritaBasladi == false) {
            throw new DosyaHatasi(dosya, satirNo, "HARITA satiri bulunamadi");
        }
        if (okunanSatir < yukseklik) {
            throw new DosyaHatasi(dosya, satirNo, "eksik harita satiri var");
        }

        Harita harita = new Harita(genislik, yukseklik, enerji, zeminler);

        for (int no = 1; no <= Sabitler.MAX_ROBOT; no++) {
            if (robotGovdesi[no] != null) {
                if (basX[no] == -1) {
                    throw new DosyaHatasi(dosya, satirNo, "ROBOT " + no + " yazilmis ama haritada yok");
                }
                harita.robotEkle(new Robot(no, robotGovdesi[no], basX[no], basY[no], enerji));
            }
        }
        return harita;
    }
}
