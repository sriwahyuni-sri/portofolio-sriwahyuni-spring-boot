package com.example.portofolio.model;

import java.util.List;

public class Experience {
    private String peran;
    private String organisasi;
    private String periode;
    private String kategori;
    private List<String> poin;

    public Experience(String peran, String organisasi, String periode, String kategori, List<String> poin) {
        this.peran = peran;
        this.organisasi = organisasi;
        this.periode = periode;
        this.kategori = kategori;
        this.poin = poin;
    }

    public String getPeran() { return peran; }
    public String getOrganisasi() { return organisasi; }
    public String getPeriode() { return periode; }
    public String getKategori() { return kategori; }
    public List<String> getPoin() { return poin; }
}
