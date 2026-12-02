class Sag extends Komut {

    @Override
    void uygula(Robot r, Harita h) {
        r.sagaDon();
    }

    @Override
    String yazi() {
        return "SAG";
    }
}
