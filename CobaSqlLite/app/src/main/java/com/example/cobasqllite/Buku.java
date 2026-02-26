package com.example.cobasqllite;

public class Buku {
    private int id;
    private String judul;
    private String pengarang;
    private int tahun;
    public Buku() {
    }
    public Buku(String judul, String pengarang, int tahun) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
    }
    // Getter dan Setter
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getPengarang() {
        return pengarang;
    }
    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }
    public int getTahun() {
        return tahun;
    }
    public void setTahun(int tahun) {
        this.tahun = tahun;
    }
}