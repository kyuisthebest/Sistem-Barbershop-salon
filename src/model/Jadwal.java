package model;

import contract.DapatDijadwalkan;

public class Jadwal implements DapatDijadwalkan {
    private String hari;
    private String jam;
    private boolean terisi;

    public Jadwal(String hari, String jam) {
        this.hari = hari;
        this.jam = jam;
    }
    public String getHari() { return hari; }
    public String getJam() { return jam; }
    public void kosongkan() { terisi = false; }

    @Override public boolean cekKetersediaan() { return !terisi; }
    @Override public void jadwalkan() {
        if (terisi) throw new IllegalStateException("Slot sudah terisi");
        terisi = true;
    }
    @Override public String toString() {
        return hari + " " + jam + (terisi ? " (terisi)" : " (tersedia)");
    }
}
