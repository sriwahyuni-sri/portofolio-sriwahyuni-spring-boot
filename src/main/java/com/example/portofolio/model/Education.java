package com.example.portofolio.model;

public class Education {
    private String institusi;
    private String jurusan;
    private String tahun;
    private String catatan;
    private String alamat;
    private double latitude;
    private double longitude;
    private String mapQuery;

    public Education(String institusi, String jurusan, String tahun, String catatan,
                     String alamat, double latitude, double longitude, String mapQuery) {
        this.institusi = institusi;
        this.jurusan = jurusan;
        this.tahun = tahun;
        this.catatan = catatan;
        this.alamat = alamat;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mapQuery = mapQuery;
    }

    public String getInstitusi() { return institusi; }
    public String getJurusan() { return jurusan; }
    public String getTahun() { return tahun; }
    public String getCatatan() { return catatan; }
    public String getAlamat() { return alamat; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getMapQuery() { return mapQuery; }
}
