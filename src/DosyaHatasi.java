class DosyaHatasi extends Exception {

    DosyaHatasi(String dosya, int satirNo, String neden) {
        super("HATA: " + dosya + " satir " + satirNo + ": " + neden);
    }
}
