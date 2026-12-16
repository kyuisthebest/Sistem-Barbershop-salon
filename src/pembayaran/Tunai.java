package pembayaran;

import diskon.DiskonStrategy;
import model.Booking;

public class Tunai extends Pembayaran {
    public Tunai(Booking b, DiskonStrategy d) { super(b, d); }
    @Override protected double getBiayaAdmin() { return 0; }
    @Override protected String getNamaMetode() { return "Tunai"; }
    @Override public boolean bayar(double jumlah) {
        if (jumlah < getTotal()) {
            System.out.println("Uang kurang. Total: Rp" + (long) getTotal());
            return false;
        }
        System.out.println("Kembalian: Rp" + (long) (jumlah - getTotal()));
        return selesaikan();
    }
}
