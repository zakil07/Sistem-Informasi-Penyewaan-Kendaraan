public class Motor extends Kendaraan {
    private final int kapasitasMesin;

    public Motor(String nomorPlat, String merek, double tarifHarian, int kapasitasMesin) {
        super(nomorPlat, merek, tarifHarian);
        this.kapasitasMesin = kapasitasMesin;
    }

    public int getKapasitasMesin() {
        return kapasitasMesin;
    }

    @Override
    public double hitungTarif(int hari) {
        return getTarifHarian() * hari;
    }
}