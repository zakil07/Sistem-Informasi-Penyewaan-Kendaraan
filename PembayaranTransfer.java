public class PembayaranTransfer implements MetodePembayaran {
    @Override
    public boolean prosesPembayaran(double jumlah) {
        System.out.printf("Pembayaran transfer sebesar Rp%.0f berhasil.%n", jumlah);
        return true;
    }
}