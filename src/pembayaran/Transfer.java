package pembayaran;

import diskon.DiskonStrategy;
import model.Booking;

public class Transfer extends Pembayaran {
    public Transfer(Booking b, DiskonStrategy d) { super(b, d); }
    @Override protected double getBiayaAdmin() { return 2500; }
    @Override protected String getNamaMetode() { return "Transfer Bank"; }
    @Override public boolean bayar(double jumlah) {
        System.out.println("Menunggu konfirmasi transfer ke rekening salon...");
        if (jumlah < getTotal()) { System.out.println("Nominal transfer kurang."); return false; }
        return selesaikan();
    }
}
