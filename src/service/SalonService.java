package service;

import diskon.DiskonMember;
import diskon.DiskonPromo;
import diskon.DiskonStrategy;
import diskon.TanpaDiskon;
import layanan.Layanan;
import layanan.LayananFactory;
import model.Booking;
import model.Jadwal;
import model.Kapster;
import model.Pelanggan;
import model.StatusBooking;
import pembayaran.Pembayaran;
import pembayaran.QRIS;
import pembayaran.Transfer;
import pembayaran.Tunai;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SalonService {
    private List<Kapster> daftarKapster = new ArrayList<>();      // aggregation
    private List<Booking> daftarBooking = new ArrayList<>();
    private Map<String, Pelanggan> daftarPelanggan = new HashMap<>();
    private List<Pembayaran> daftarPembayaran = new ArrayList<>();

    public void tambahKapster(Kapster k) { daftarKapster.add(k); }
    public void daftarkanPelanggan(Pelanggan p) { daftarPelanggan.put(p.getId(), p); }
    public List<Kapster> getDaftarKapster() { return daftarKapster; }
    public List<Booking> getDaftarBooking() { return daftarBooking; }
    public Map<String, Pelanggan> getDaftarPelanggan() { return daftarPelanggan; }

    public Pelanggan cariPelanggan(String id) { return daftarPelanggan.get(id); }
    public Kapster cariKapster(String id) {
        for (Kapster k : daftarKapster) if (k.getId().equalsIgnoreCase(id)) return k;
        return null;
    }
    public Booking cariBooking(String id) {
        for (Booking b : daftarBooking) if (b.getId().equalsIgnoreCase(id)) return b;
        return null;
    }

    // ALUR 1: Booking
    public Booking buatBooking(String idPelanggan, String idKapster, String jenisLayanan, int indexJadwal) {
        Pelanggan p = cariPelanggan(idPelanggan);
        Kapster k = cariKapster(idKapster);
        if (p == null) throw new IllegalArgumentException("Pelanggan tidak ditemukan");
        if (k == null) throw new IllegalArgumentException("Kapster tidak ditemukan");
        if (indexJadwal < 0 || indexJadwal >= k.getDaftarJadwal().size())
            throw new IllegalArgumentException("Jadwal tidak valid");
        Jadwal j = k.getDaftarJadwal().get(indexJadwal);
        if (!j.cekKetersediaan()) throw new IllegalStateException("Jadwal sudah terisi");

        Layanan l = LayananFactory.buat(jenisLayanan);   // Factory
        j.jadwalkan();
        Booking b = new Booking(p, k, l, j);
        daftarBooking.add(b);
        p.tambahRiwayat(b);
        return b;
    }

    // ALUR 2: Pelayanan
    public void mulaiLayanan(String idBooking) { ambil(idBooking).mulai(); }
    public void selesaiLayanan(String idBooking) { ambil(idBooking).selesai(); }

    // ALUR 3: Pembayaran
    public Pembayaran buatPembayaran(String idBooking, String metode, DiskonStrategy diskon) {
        Booking b = ambil(idBooking);
        if (b.getStatus() != StatusBooking.SELESAI)
            throw new IllegalStateException("Layanan belum selesai, belum bisa dibayar");
        Pembayaran p;
        switch (metode.toLowerCase()) {
            case "tunai":    p = new Tunai(b, diskon); break;
            case "qris":     p = new QRIS(b, diskon); break;
            case "transfer": p = new Transfer(b, diskon); break;
            default: throw new IllegalArgumentException("Metode bayar tidak dikenal");
        }
        daftarPembayaran.add(p);
        return p;
    }

    public DiskonStrategy pilihDiskon(Pelanggan p, double promoPersen) {
        if (promoPersen > 0) return new DiskonPromo(promoPersen);
        return p.isMember() ? new DiskonMember() : new TanpaDiskon();
    }

    public double totalPendapatan() {
        double sum = 0;
        for (Pembayaran p : daftarPembayaran) if (p.isLunas()) sum += p.getTotal();
        return sum;
    }

    private Booking ambil(String id) {
        Booking b = cariBooking(id);
        if (b == null) throw new IllegalArgumentException("Booking tidak ditemukan");
        return b;
    }
}
