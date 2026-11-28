package id.ac.uniska.pbo2.kelompokcontoh.model;

public class Lapangan {

    private String kode;
    private String nama;
    private String jenis;
    private int tarifPerJam;

    public Lapangan(String kode, String nama, String jenis, int tarifPerJam) {
        this.kode = kode;
        this.nama = nama;
        this.jenis = jenis;
        this.tarifPerJam = tarifPerJam;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }
}
