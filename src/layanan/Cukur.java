package layanan;

public class Cukur extends Layanan {
    public Cukur() { super("Cukur Jenggot/Kumis", 20000); }
    @Override public double hitungHarga() { return getHargaDasar(); }
    @Override public int getDurasi() { return 15; }
}
