package diskon;

public class DiskonPromo implements DiskonStrategy {
    private double persen;
    public DiskonPromo(double persen) {
        if (persen < 0 || persen > 100) throw new IllegalArgumentException("Persen harus 0-100");
        this.persen = persen;
    }
    @Override public double hitungDiskon(double total) { return total * persen / 100; }
    @Override public String getNama() { return "Promo " + persen + "%"; }
}
