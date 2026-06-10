package com.example.campuinformationapp;

import java.io.Serializable;

public class CampusItem implements Serializable {
    private String nama;
    private String kategori;
    private String deskripsi;
    private String gambarUrl;
    private double latitude;
    private double longitude;

    public CampusItem(String nama, String kategori, String deskripsi, String gambarUrl, double latitude, double longitude) {
        this.nama = nama;
        this.kategori = kategori;
        this.deskripsi = deskripsi;
        this.gambarUrl = gambarUrl;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public String getDeskripsi() { return deskripsi; }
    public String getGambarUrl() { return gambarUrl; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}