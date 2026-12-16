package diskon;

public class TanpaDiskon implements DiskonStrategy {
    @Override public double hitungDiskon(double total) { return 0; }
    @Override public String getNama() { return "Tanpa Diskon"; }
}
