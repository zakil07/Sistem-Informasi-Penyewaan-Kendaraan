public class Mobil extends Kendaraan {
    private final int jumlahKursi;

    public Mobil(String nomorPlat, String merek, double tarifHarian, int jumlahKursi) {
        super(nomorPlat, merek, tarifHarian);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi() {
        return jumlahKursi;
    }

    @Override
    public double hitungTarif(int hari) {
        return getTarifHarian() * hari;
    }
}