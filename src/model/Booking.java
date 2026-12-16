package model;

import layanan.Layanan;

public class Booking {
    private static int counter = 0;
    private String id;
    private Pelanggan pelanggan;   // association
    private Kapster kapster;       // association
    private Layanan layanan;
    private Jadwal jadwal;
    private StatusBooking status;

    public Booking(Pelanggan p, Kapster k, Layanan l, Jadwal j) {
        this.id = "BK" + String.format("%03d", ++counter);
        this.pelanggan = p;
        this.kapster = k;
        this.layanan = l;
        this.jadwal = j;
        this.status = StatusBooking.MENUNGGU;
    }
    public String getId() { return id; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Kapster getKapster() { return kapster; }
    public Layanan getLayanan() { return layanan; }
    public Jadwal getJadwal() { return jadwal; }
    public StatusBooking getStatus() { return status; }

    public void mulai() {
        if (status != StatusBooking.MENUNGGU) throw new IllegalStateException("Booking bukan berstatus MENUNGGU");
        status = StatusBooking.DIKERJAKAN;
    }
    public void selesai() {
        if (status != StatusBooking.DIKERJAKAN) throw new IllegalStateException("Booking belum DIKERJAKAN");
        status = StatusBooking.SELESAI;
    }
    public void tandaiLunas() { status = StatusBooking.LUNAS; }
    public void batal() {
        if (status != StatusBooking.MENUNGGU) throw new IllegalStateException("Hanya booking MENUNGGU yang bisa dibatalkan");
        status = StatusBooking.BATAL;
        jadwal.kosongkan();
    }
    @Override public String toString() {
        return id + " | " + pelanggan.getNama() + " | " + kapster.getNama() + " | "
             + layanan.getNama() + " | " + jadwal.getHari() + " " + jadwal.getJam() + " | " + status;
    }
}
