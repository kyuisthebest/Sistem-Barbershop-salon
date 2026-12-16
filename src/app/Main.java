package app;

import layanan.Creambath;
import layanan.Cukur;
import layanan.Layanan;
import layanan.LayananFactory;
import model.Admin;
import model.Booking;
import model.Jadwal;
import model.Kapster;
import model.Orang;
import model.Pelanggan;
import pembayaran.Pembayaran;
import service.SalonService;

import java.util.Scanner;

public class Main {
    static SalonService salon = new SalonService();
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        demoPolymorphism();
        int pilih;
        do {
            System.out.println("\n=== BARBERSHOP/SALON ===");
            System.out.println("1. Lihat kapster & jadwal");
            System.out.println("2. Buat booking");
            System.out.println("3. Mulai layanan");
            System.out.println("4. Selesai layanan");
            System.out.println("5. Bayar");
            System.out.println("6. Daftar booking");
            System.out.println("7. Daftar orang (demo polymorphism)");
            System.out.println("8. Total pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = bacaInt();
            try {
                switch (pilih) {
                    case 1: lihatJadwal(); break;
                    case 2: buatBooking(); break;
                    case 3: System.out.print("ID Booking: "); salon.mulaiLayanan(in.nextLine().trim()); System.out.println("Layanan dimulai."); break;
                    case 4: System.out.print("ID Booking: "); salon.selesaiLayanan(in.nextLine().trim()); System.out.println("Layanan selesai."); break;
                    case 5: bayar(); break;
                    case 6: for (Booking b : salon.getDaftarBooking()) System.out.println(b); break;
                    case 7: daftarOrang(); break;
                    case 8: System.out.printf("Total pendapatan: Rp%,.0f%n", salon.totalPendapatan()); break;
                    case 0: System.out.println("Terima kasih!"); break;
                    default: System.out.println("Menu tidak valid.");
                }
            } catch (RuntimeException e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        } while (pilih != 0);
    }

    static void seedData() {
        Kapster k1 = new Kapster("K01", "Budi", "0811111", "Potong & Cukur");
        Kapster k2 = new Kapster("K02", "Sinta", "0822222", "Creambath & Warna");
        String[] jam = {"09:00", "10:00", "11:00"};
        for (String j : jam) { k1.tambahJadwal(new Jadwal("Senin", j)); k2.tambahJadwal(new Jadwal("Senin", j)); }
        salon.tambahKapster(k1);
        salon.tambahKapster(k2);
        salon.daftarkanPelanggan(new Pelanggan("P01", "Andi", "0833333", true));
        salon.daftarkanPelanggan(new Pelanggan("P02", "Rina", "0844444", false));
    }

    // Bukti dynamic dispatch
    static void demoPolymorphism() {
        System.out.println("--- Demo Polymorphism (Layanan) ---");
        java.util.List<Layanan> daftar = new java.util.ArrayList<>();
        for (String j : new String[]{"potong", "cukur", "creambath", "warna"}) daftar.add(LayananFactory.buat(j));
        for (Layanan l : daftar)
            System.out.printf("%-22s Rp%,.0f  (%d menit)%n", l.getNama(), l.hitungHarga(), l.getDurasi());
    }

    static void lihatJadwal() {
        for (Kapster k : salon.getDaftarKapster()) {
            System.out.println(k + " - " + k.getSpesialisasi());
            int i = 0;
            for (Jadwal j : k.getDaftarJadwal()) System.out.println("   [" + (i++) + "] " + j);
        }
    }

    static void buatBooking() {
        System.out.print("ID Pelanggan (P01/P02): "); String p = in.nextLine().trim();
        System.out.print("ID Kapster (K01/K02): ");   String k = in.nextLine().trim();
        System.out.print("Layanan (potong/cukur/creambath/warna): "); String l = in.nextLine().trim();
        System.out.print("Nomor jadwal: "); int j = bacaInt();
        Booking b = salon.buatBooking(p, k, l, j);
        System.out.println("Booking dibuat: " + b);
    }

    static void bayar() {
        System.out.print("ID Booking: "); String id = in.nextLine().trim();
        Booking b = salon.cariBooking(id);
        if (b == null) throw new IllegalArgumentException("Booking tidak ditemukan");
        System.out.print("Promo % (0 jika tidak ada): "); double promo = bacaInt();
        System.out.print("Metode (tunai/qris/transfer): "); String m = in.nextLine().trim();
        Pembayaran p = salon.buatPembayaran(id, m, salon.pilihDiskon(b.getPelanggan(), promo));
        System.out.printf("Total bayar: Rp%,.0f%n", p.getTotal());
        System.out.print("Jumlah uang/nominal: "); double jml = bacaInt();
        if (p.bayar(jml)) p.getStruk().cetak();
    }

    static void daftarOrang() {
        java.util.List<Orang> semua = new java.util.ArrayList<>();
        semua.addAll(salon.getDaftarPelanggan().values());
        semua.addAll(salon.getDaftarKapster());
        semua.add(new Admin("A01", "Owner", "0855555", "admin123"));
        for (Orang o : semua) System.out.println(o);   // getPeran() beda tiap subclass
    }

    static int bacaInt() {
        try { return Integer.parseInt(in.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}
