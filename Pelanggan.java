public class Pelanggan {
    private final String idPelanggan;
    private final String nama;
    private final String nomorTelepon;

    public Pelanggan(String idPelanggan, String nama, String nomorTelepon) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    @Override
    public String toString() {
        return idPelanggan + " | " + nama + " | " + nomorTelepon;
    }
}