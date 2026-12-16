package pembayaran;

import contract.DapatDibayar;
import diskon.DiskonStrategy;
import model.Booking;

public abstract class Pembayaran implements DapatDibayar {
    private Booking booking;
    private DiskonStrategy diskon;   // dependency ke Strategy
    private double subtotal;
    private double nilaiDiskon;
    private boolean lunas;
    private Struk struk;             // composition: dibuat & dimiliki Pembayaran

    public Pembayaran(Booking booking, DiskonStrategy diskon) {
        this.booking = booking;
        this.diskon = diskon;
        this.subtotal = booking.getLayanan().hitungHarga();
        this.nilaiDiskon = diskon.hitungDiskon(subtotal);
    }

    protected abstract double getBiayaAdmin();
    protected abstract String getNamaMetode();

    @Override public double getTotal() { return subtotal - nilaiDiskon + getBiayaAdmin(); }
    public boolean isLunas() { return lunas; }
    public Struk getStruk() { return struk; }
    protected Booking getBooking() { return booking; }

    // dipanggil subclass setelah validasi khas metodenya lolos
    protected boolean selesaikan() {
        lunas = true;
        booking.tandaiLunas();
        struk = new Struk(booking, subtotal, nilaiDiskon, diskon.getNama(),
                          getBiayaAdmin(), getTotal(), getNamaMetode());
        return true;
    }
}
