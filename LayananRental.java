import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LayananRental {
    private final List<Kendaraan> daftarKendaraan = new ArrayList<>();
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();
    private final List<Penyewaan> daftarPenyewaan = new ArrayList<>();
    private final List<Pengembalian> daftarPengembalian = new ArrayList<>();

    public void tambahKendaraan(Kendaraan kendaraan) {
        if (cariKendaraan(kendaraan.getNomorPlat()) != null) {
            throw new IllegalArgumentException("Nomor plat sudah terdaftar.");
        }

        daftarKendaraan.add(kendaraan);
    }

    public void tambahPelanggan(Pelanggan pelanggan) {
        if (cariPelanggan(pelanggan.getIdPelanggan()) != null) {
            throw new IllegalArgumentException("ID pelanggan sudah terdaftar.");
        }

        daftarPelanggan.add(pelanggan);
    }

    public Kendaraan cariKendaraan(String nomorPlat) {
        for (Kendaraan kendaraan : daftarKendaraan) {
            if (kendaraan.getNomorPlat().equalsIgnoreCase(nomorPlat)) {
                return kendaraan;
            }
        }

        return null;
    }

    public Pelanggan cariPelanggan(String idPelanggan) {
        for (Pelanggan pelanggan : daftarPelanggan) {
            if (pelanggan.getIdPelanggan().equalsIgnoreCase(idPelanggan)) {
                return pelanggan;
            }
        }

        return null;
    }

    public Penyewaan cariPenyewaan(String idPenyewaan) {
        for (Penyewaan penyewaan : daftarPenyewaan) {
            if (penyewaan.getIdPenyewaan().equalsIgnoreCase(idPenyewaan)) {
                return penyewaan;
            }
        }

        return null;
    }

    public Penyewaan buatPenyewaan(
            String idPelanggan,
            String nomorPlat,
            int lamaSewa,
            LocalDate tanggalSewa
    ) {
        Pelanggan pelanggan = cariPelanggan(idPelanggan);
        Kendaraan kendaraan = cariKendaraan(nomorPlat);

        if (pelanggan == null) {
            throw new IllegalArgumentException("Pelanggan tidak ditemukan.");
        }

        if (kendaraan == null) {
            throw new IllegalArgumentException("Kendaraan tidak ditemukan.");
        }

        if (!kendaraan.cekTersedia()) {
            throw new IllegalArgumentException("Kendaraan sedang disewa.");
        }

        String id = "S" + String.format("%03d", daftarPenyewaan.size() + 1);

        Penyewaan penyewaan = new Penyewaan(
                id,
                pelanggan,
                kendaraan,
                tanggalSewa,
                lamaSewa
        );

        kendaraan.ubahStatus(false);
        daftarPenyewaan.add(penyewaan);

        return penyewaan;
    }

    public Pembayaran prosesPembayaran(
            String idPenyewaan,
            MetodePembayaran metodePembayaran
    ) {
        Penyewaan penyewaan = cariPenyewaan(idPenyewaan);

        if (penyewaan == null) {
            throw new IllegalArgumentException("Penyewaan tidak ditemukan.");
        }

        if (!penyewaan.isAktif()) {
            throw new IllegalArgumentException("Penyewaan sudah selesai.");
        }

        if (penyewaan.getPembayaran() != null
                && penyewaan.getPembayaran().isLunas()) {
            throw new IllegalArgumentException("Penyewaan sudah dibayar.");
        }

        String idPembayaran = "B" + String.format("%03d", daftarPenyewaan.indexOf(penyewaan) + 1);

        Pembayaran pembayaran = new Pembayaran(
                idPembayaran,
                penyewaan.getTotalBiaya(),
                metodePembayaran
        );

        pembayaran.proses();
        penyewaan.setPembayaran(pembayaran);

        return pembayaran;
    }

    public Pengembalian prosesPengembalian(
            String idPenyewaan,
            LocalDate tanggalKembali
    ) {
        Penyewaan penyewaan = cariPenyewaan(idPenyewaan);

        if (penyewaan == null) {
            throw new IllegalArgumentException("Penyewaan tidak ditemukan.");
        }

        if (!penyewaan.isAktif()) {
            throw new IllegalArgumentException("Penyewaan sudah dikembalikan.");
        }

        if (penyewaan.getPembayaran() == null
                || !penyewaan.getPembayaran().isLunas()) {
            throw new IllegalArgumentException(
                    "Pembayaran harus diselesaikan sebelum pengembalian diproses."
            );
        }

        String idPengembalian =
                "K" + String.format("%03d", daftarPengembalian.size() + 1);

        Pengembalian pengembalian = new Pengembalian(
                idPengembalian,
                penyewaan,
                tanggalKembali
        );

        penyewaan.selesaikan();
        penyewaan.getKendaraan().ubahStatus(true);
        daftarPengembalian.add(pengembalian);

        return pengembalian;
    }

    public List<Kendaraan> getDaftarKendaraan() {
        return daftarKendaraan;
    }

    public List<Pelanggan> getDaftarPelanggan() {
        return daftarPelanggan;
    }

    public List<Penyewaan> getDaftarPenyewaan() {
        return daftarPenyewaan;
    }

    public List<Pengembalian> getDaftarPengembalian() {
        return daftarPengembalian;
    }
}