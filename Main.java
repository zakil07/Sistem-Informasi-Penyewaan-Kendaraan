import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final LayananRental LAYANAN = new LayananRental();

    public static void main(String[] args) {
        isiDataContoh();

        boolean berjalan = true;

        while (berjalan) {
            tampilkanMenu();
            String pilihan = INPUT.nextLine().trim();

            try {
                switch (pilihan) {
                    case "1":
                        tampilkanKendaraan();
                        break;
                    case "2":
                        tampilkanPelanggan();
                        break;
                    case "3":
                        tambahPelanggan();
                        break;
                    case "4":
                        buatPenyewaan();
                        break;
                    case "5":
                        prosesPembayaran();
                        break;
                    case "6":
                        prosesPengembalian();
                        break;
                    case "7":
                        tampilkanRiwayatPenyewaan();
                        break;
                    case "0":
                        berjalan = false;
                        System.out.println("Program selesai. Terima kasih.");
                        break;
                    default:
                        System.out.println("Pilihan tidak dikenal.");
                }
            } catch (IllegalArgumentException | DateTimeParseException e) {
                System.out.println("Gagal: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }

            System.out.println();
        }

        INPUT.close();
    }

    private static void isiDataContoh() {
        LAYANAN.tambahKendaraan(
                new Mobil("B1234ABC", "Toyota Avanza", 400000, 7)
        );
        LAYANAN.tambahKendaraan(
                new Mobil("B5678DEF", "Honda Brio", 350000, 5)
        );
        LAYANAN.tambahKendaraan(
                new Motor("D1234XYZ", "Honda Vario", 100000, 150)
        );

        LAYANAN.tambahPelanggan(
                new Pelanggan("P001", "Andi", "081234567890")
        );
        LAYANAN.tambahPelanggan(
                new Pelanggan("P002", "Siti", "081298765432")
    
    );
    }

    private static void tampilkanMenu() {
        System.out.println("=== SISTEM PENYEWAAN KENDARAAN ===");
        System.out.println("1. Lihat kendaraan");
        System.out.println("2. Lihat pelanggan");
        System.out.println("3. Tambah pelanggan");
        System.out.println("4. Buat penyewaan");
        System.out.println("5. Proses pembayaran");
        System.out.println("6. Proses pengembalian");
        System.out.println("7. Riwayat penyewaan");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void tampilkanKendaraan() {
        System.out.println("--- DAFTAR KENDARAAN ---");

        for (Kendaraan kendaraan : LAYANAN.getDaftarKendaraan()) {
            System.out.println(kendaraan);
        }
    }

    private static void tampilkanPelanggan() {
        System.out.println("--- DAFTAR PELANGGAN ---");

        for (Pelanggan pelanggan : LAYANAN.getDaftarPelanggan()) {
            System.out.println(pelanggan);
        }
    }

    private static void tambahPelanggan() {
        System.out.print("ID pelanggan: ");
        String id = INPUT.nextLine().trim();

        System.out.print("Nama: ");
        String nama = INPUT.nextLine().trim();

        System.out.print("Nomor telepon: ");
        String telepon = INPUT.nextLine().trim();

        LAYANAN.tambahPelanggan(new Pelanggan(id, nama, telepon));
        System.out.println("Pelanggan berhasil ditambahkan.");
    }

    private static void buatPenyewaan() {
        tampilkanPelanggan();
        System.out.print("Masukkan ID pelanggan: ");
        String idPelanggan = INPUT.nextLine().trim();

        tampilkanKendaraan();
        System.out.print("Masukkan nomor plat kendaraan: ");
        String nomorPlat = INPUT.nextLine().trim();

        System.out.print("Lama sewa (hari): ");
        int lamaSewa = Integer.parseInt(INPUT.nextLine().trim());

        System.out.print("Tanggal mulai sewa (YYYY-MM-DD): ");
        LocalDate tanggalSewa = LocalDate.parse(INPUT.nextLine().trim());

        Penyewaan penyewaan = LAYANAN.buatPenyewaan(
                idPelanggan,
                nomorPlat,
                lamaSewa,
                tanggalSewa
        );

        System.out.println("Penyewaan berhasil dibuat:");
        System.out.println(penyewaan);
        System.out.println("Silakan proses pembayarannya.");
    }

    private static void prosesPembayaran() {
        System.out.print("ID penyewaan: ");
        String idPenyewaan = INPUT.nextLine().trim();

        System.out.println("Pilih metode pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. Transfer");
        System.out.print("Pilihan: ");
        String pilihan = INPUT.nextLine().trim();

        MetodePembayaran metode;

        if (pilihan.equals("1")) {
            metode = new PembayaranTunai();
        } else if (pilihan.equals("2")) {
            metode = new PembayaranTransfer();
          }else {
            throw new IllegalArgumentException("Metode pembayaran tidak tersedia.");
        }

        Pembayaran pembayaran =
                LAYANAN.prosesPembayaran(idPenyewaan, metode);

        System.out.println(
                "Status pembayaran: "
                        + (pembayaran.isLunas() ? "Lunas" : "Belum lunas")
        );
    }

    private static void prosesPengembalian() {
        System.out.print("ID penyewaan: ");
        String idPenyewaan = INPUT.nextLine().trim();

        System.out.print("Tanggal kembali aktual (YYYY-MM-DD): ");
        LocalDate tanggalKembali = LocalDate.parse(INPUT.nextLine().trim());

        Pengembalian pengembalian =
                LAYANAN.prosesPengembalian(idPenyewaan, tanggalKembali);

        System.out.println("Pengembalian berhasil diproses:");
        System.out.println(pengembalian);
    }

    private static void tampilkanRiwayatPenyewaan() {
        System.out.println("--- RIWAYAT PENYEWAAN ---");

        if (LAYANAN.getDaftarPenyewaan().isEmpty()) {
            System.out.println("Belum ada transaksi penyewaan.");
            return;
        }

        for (Penyewaan penyewaan : LAYANAN.getDaftarPenyewaan()) {
            System.out.println(penyewaan);
        }
    }
}