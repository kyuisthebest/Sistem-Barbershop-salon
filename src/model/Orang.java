package model;

public abstract class Orang {
    private String id;
    private String nama;
    private String noHp;

    public Orang(String id, String nama, String noHp) {
        this.id = id;
        setNama(nama);
        this.noHp = noHp;
    }
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }
    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama tidak boleh kosong");
        this.nama = nama;
    }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public abstract String getPeran();   // dipakai untuk polymorphism

    @Override public String toString() { return "[" + getPeran() + "] " + id + " - " + nama; }
}
