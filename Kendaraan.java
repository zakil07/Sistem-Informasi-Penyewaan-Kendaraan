public abstract class Kendaraan implements DapatDisewakan {
    private final String nomorPlat;
    private final String merek;
    private final double tarifHarian;
    private boolean tersedia;

    public Kendaraan(String nomorPlat, String merek, double tarifHarian) {
        this.nomorPlat = nomorPlat;
        this.merek = merek;
        this.tarifHarian = tarifHarian;
        this.tersedia = true;
    }

    public abstract double hitungTarif(int hari);

    public String getNomorPlat() {
        return nomorPlat;
    }

    public String getMerek() {
        return merek;
    }

    public double getTarifHarian() {
        return tarifHarian;
    }

    @Override
    public boolean cekTersedia() {
        return tersedia;
    }

    @Override
    public void ubahStatus(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getStatus() {
        return tersedia ? "Tersedia" : "Sedang disewa";
    }

    @Override
    public String toString() {
        return nomorPlat + " | " + getClass().getSimpleName()
                + " " + merek
                + " | Tarif/hari: Rp" + String.format("%.0f", tarifHarian)
                + " | " + getStatus();
    }
}