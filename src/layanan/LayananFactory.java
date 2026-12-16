package layanan;

public class LayananFactory {
    public static Layanan buat(String jenis) {
        switch (jenis.toLowerCase()) {
            case "potong":    return new PotongRambut();
            case "cukur":     return new Cukur();
            case "creambath": return new Creambath();
            case "warna":     return new Pewarnaan();
            default: throw new IllegalArgumentException("Jenis layanan tidak dikenal: " + jenis);
        }
    }
}
