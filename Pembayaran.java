public class Pembayaran {
    private final String idPembayaran;
    private final double jumlah;
    private final MetodePembayaran metodePembayaran;
    private boolean lunas;

    public Pembayaran(
            String idPembayaran,
            double jumlah,
            MetodePembayaran metodePembayaran
    ) {
        this.idPembayaran = idPembayaran;
        this.jumlah = jumlah;
        this.metodePembayaran = metodePembayaran;
        this.lunas = false;
    }

    public boolean proses() {
        lunas = metodePembayaran.prosesPembayaran(jumlah);
        return lunas;
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public double getJumlah() {
        return jumlah;
    }

    public boolean isLunas() {
        return lunas;
    }
}