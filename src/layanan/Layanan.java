package layanan;

public abstract class Layanan {
    private String nama;
    private double hargaDasar;

    public Layanan(String nama, double hargaDasar) {
        this.nama = nama;
        setHargaDasar(hargaDasar);
    }
    public String getNama() { return nama; }
    public double getHargaDasar() { return hargaDasar; }
    public void setHargaDasar(double h) {
        if (h < 0) throw new IllegalArgumentException("Harga tidak boleh negatif");
        this.hargaDasar = h;
    }

    public abstract double hitungHarga();   // beda tiap jenis layanan
    public abstract int getDurasi();        // menit
}
