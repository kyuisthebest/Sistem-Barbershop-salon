package pembayaran;

import diskon.DiskonStrategy;
import model.Booking;

public class QRIS extends Pembayaran {
    public QRIS(Booking b, DiskonStrategy d) { super(b, d); }
    @Override protected double getBiayaAdmin() { return 1000; }
    @Override protected String getNamaMetode() { return "QRIS"; }
    @Override public boolean bayar(double jumlah) {
        System.out.println("Memindai QRIS... nominal harus pas Rp" + (long) getTotal());
        if (jumlah != getTotal()) { System.out.println("Nominal tidak sesuai."); return false; }
        return selesaikan();
    }
}
