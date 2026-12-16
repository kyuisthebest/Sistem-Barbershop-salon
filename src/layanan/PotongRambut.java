package layanan;

public class PotongRambut extends Layanan {
    public PotongRambut() { super("Potong Rambut", 35000); }
    @Override public double hitungHarga() { return getHargaDasar(); }
    @Override public int getDurasi() { return 30; }
}
