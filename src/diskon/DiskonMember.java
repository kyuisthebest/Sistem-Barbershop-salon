package diskon;

public class DiskonMember implements DiskonStrategy {
    @Override public double hitungDiskon(double total) { return total * 0.10; }
    @Override public String getNama() { return "Diskon Member 10%"; }
}
