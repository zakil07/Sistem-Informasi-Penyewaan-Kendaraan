import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Penyewaan {
    private final String idPenyewaan;
    private final Pelanggan pelanggan;
    private final Kendaraan kendaraan;
    private final LocalDate tanggalSewa;
    private final LocalDate tanggalRencanaKembali;
    private final int lamaSewa;
    private final double totalBiaya;

    private Pembayaran pembayaran;
    private boolean aktif;

    public Penyewaan(
            String idPenyewaan,
            Pelanggan pelanggan,
            Kendaraan kendaraan,
            LocalDate tanggalSewa,
            int lamaSewa
    ) {
        if (lamaSewa <= 0) {
            throw new IllegalArgumentException("Lama sewa harus lebih dari 0 hari.");
        }

        this.idPenyewaan = idPenyewaan;
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.tanggalSewa = tanggalSewa;
        this.lamaSewa = lamaSewa;
        this.tanggalRencanaKembali = tanggalSewa.plusDays(lamaSewa);
        this.totalBiaya = hitungTotal();
        this.aktif = true;
    }

    public double hitungTotal() {
        return kendaraan.hitungTarif(lamaSewa);
    }

    public String getIdPenyewaan() {
        return idPenyewaan;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public LocalDate getTanggalRencanaKembali() {
        return tanggalRencanaKembali;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public Pembayaran getPembayaran() {
        return pembayaran;
    }

    public void setPembayaran(Pembayaran pembayaran) {
        this.pembayaran = pembayaran;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void selesaikan() {
        aktif = false;
    }

    @Override
    public String toString() {
        String status = aktif ? "Aktif" : "Selesai";

        return idPenyewaan
                + " | Pelanggan: " + pelanggan.getNama()
                + " | Kendaraan: " + kendaraan.getNomorPlat()
                + " | Sewa: " + tanggalSewa
                + " | Rencana kembali: " + tanggalRencanaKembali
                + " | Total: Rp" + String.format("%.0f", totalBiaya)
                + " | " + status;
    }
}