package model;

import java.util.ArrayList;
import java.util.List;

public class Pelanggan extends Orang {
    private boolean member;
    private List<Booking> riwayat = new ArrayList<>();

    public Pelanggan(String id, String nama, String noHp, boolean member) {
        super(id, nama, noHp);
        this.member = member;
    }
    public boolean isMember() { return member; }
    public void setMember(boolean member) { this.member = member; }
    public void tambahRiwayat(Booking b) { riwayat.add(b); }
    public List<Booking> getRiwayat() { return riwayat; }
    @Override public String getPeran() { return member ? "Pelanggan Member" : "Pelanggan"; }
}
