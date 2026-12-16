package layanan;

public class Creambath extends Layanan {
    public Creambath() { super("Creambath", 60000); }
    @Override public double hitungHarga() { return getHargaDasar() + 10000; } // + biaya pijat
    @Override public int getDurasi() { return 45; }
}
