package org.example.model;

public class Karyawan {
    private String npk;
    private String namaDepan;
    private String NamaBlkg;
    private Double gajiDasar;

    public Karyawan(String npk, String namaDepan, String namaBlkg, Double gajiDasar) {
        this.npk = npk;
        this.namaDepan = namaDepan;
        this.NamaBlkg = namaBlkg;
        this.gajiDasar = gajiDasar;
    }

    public String getNpk() {
        return npk;
    }

    public void setNpk(String npk) {
        this.npk = npk;
    }

    public String getNamaDepan() {
        return namaDepan;
    }

    public void setNamaDepan(String namaDepan) {
        this.namaDepan = namaDepan;
    }

    public String getNamaBlkg() {
        return NamaBlkg;
    }

    public void setNamaBlkg(String namaBlkg) {
        NamaBlkg = namaBlkg;
    }

    public Double getGajiDasar() {
        return gajiDasar;
    }

    public void setGajiBesar(Double gajiDasar) {
        this.gajiDasar = gajiDasar;
    }
}
