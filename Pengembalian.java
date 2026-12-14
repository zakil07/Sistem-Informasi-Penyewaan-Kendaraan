import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Pengembalian {
    private static final double DENDA_PER_HARI = 50000;

    private final String idPengembalian;
    private final Penyewaan penyewaan;
    private final LocalDate tanggalKembali;
    private final long hariTerlambat;
    private final double denda;

    public Pengembalian(
            String idPengembalian,
            Penyewaan penyewaan,
            LocalDate tanggalKembali
    ) {
        this.idPengembalian = idPengembalian;
        this.penyewaan = penyewaan;
        this.tanggalKembali = tanggalKembali;
        this.hariTerlambat = hitungHariTerlambat();
        this.denda = hitungDenda();
    }

    private long hitungHariTerlambat() {
        long selisih = ChronoUnit.DAYS.between(
                penyewaan.getTanggalRencanaKembali(),
                tanggalKembali
        );

        return Math.max(0, selisih);
    }

    public double hitungDenda() {
        return hariTerlambat * DENDA_PER_HARI;
    }

    public String getIdPengembalian() {
        return idPengembalian;
    }

    public Penyewaan getPenyewaan() {
        return penyewaan;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public long getHariTerlambat() {
        return hariTerlambat;
    }

    public double getDenda() {
        return denda;
    }

    @Override
    public String toString() {
        return idPengembalian
                + " | Penyewaan: " + penyewaan.getIdPenyewaan()
                + " | Tanggal kembali: " + tanggalKembali
                + " | Terlambat: " + hariTerlambat + " hari"
                + " | Denda: Rp" + String.format("%.0f", denda);
    }
}