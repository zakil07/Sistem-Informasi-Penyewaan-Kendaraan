public class PembayaranTunai implements MetodePembayaran {
    @Override
    public boolean prosesPembayaran(double jumlah) {
        System.out.printf("Pembayaran tunai sebesar Rp%.0f berhasil.%n", jumlah);
        return true;
    }
}