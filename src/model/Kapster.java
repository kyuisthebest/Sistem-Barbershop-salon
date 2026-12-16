package model;

import java.util.ArrayList;
import java.util.List;

public class Kapster extends Orang {
    private String spesialisasi;
    private List<Jadwal> daftarJadwal = new ArrayList<>();

    public Kapster(String id, String nama, String noHp, String spesialisasi) {
        super(id, nama, noHp);
        this.spesialisasi = spesialisasi;
    }
    public String getSpesialisasi() { return spesialisasi; }
    public void tambahJadwal(Jadwal j) { daftarJadwal.add(j); }
    public List<Jadwal> getDaftarJadwal() { return daftarJadwal; }
    @Override public String getPeran() { return "Kapster"; }
}
