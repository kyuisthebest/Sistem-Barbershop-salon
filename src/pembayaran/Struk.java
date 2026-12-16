package pembayaran;

import layanan.Layanan;
import model.Booking;
import model.Kapster;
import model.Pelanggan;

public class Struk {
    private final String isi;
    public Struk(Booking b, double subtotal, double diskon, String namaDiskon,
                 double biayaAdmin, double total, String metode) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== STRUK ==========\n");
        sb.append("Booking   : ").append(b.getId()).append("\n");
        sb.append("Pelanggan : ").append(b.getPelanggan().getNama()).append("\n");
        sb.append("Kapster   : ").append(b.getKapster().getNama()).append("\n");
        sb.append("Layanan   : ").append(b.getLayanan().getNama()).append("\n");
        sb.append(String.format("Subtotal  : Rp%,.0f%n", subtotal));
        sb.append(String.format("Diskon    : -Rp%,.0f (%s)%n", diskon, namaDiskon));
        sb.append(String.format("Biaya Adm : Rp%,.0f%n", biayaAdmin));
        sb.append(String.format("TOTAL     : Rp%,.0f%n", total));
        sb.append("Metode    : ").append(metode).append("\n");
        sb.append("===========================");
        this.isi = sb.toString();
    }
    public void cetak() { System.out.println(isi); }
}
