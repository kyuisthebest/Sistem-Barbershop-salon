package layanan;

public class Pewarnaan extends Layanan {
    private static final double BIAYA_BAHAN = 50000;
    public Pewarnaan() { super("Pewarnaan Rambut", 100000); }
    @Override public double hitungHarga() { return getHargaDasar() + BIAYA_BAHAN; }
    @Override public int getDurasi() { return 90; }
}
