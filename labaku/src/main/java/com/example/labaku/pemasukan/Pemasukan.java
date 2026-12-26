/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.labaku.pemasukan;

import jakarta.persistence.*;

@Entity
@Table(name = "tabel_pemasukan")

public class Pemasukan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pemasukan")
    private int idPemasukan;

    @Column(name = "nama_barang", nullable = false)
    private String namaBarang;

    @Column(name = "jumlah", nullable = false)
    private int jumlah;

    @Column(name = "harga", nullable = false)
    private int harga;

    @Column(name = "metode_pembayaran", nullable = false)
    private String metodePembayaran;

    public Pemasukan() {
    }

    public Pemasukan(String namaBarang, int jumlah, int harga, String metodePembayaran) {
        this.namaBarang = namaBarang;
        this.jumlah = jumlah;
        this.harga = harga;
        this.metodePembayaran = metodePembayaran;
    }

    public Pemasukan(int idPemasukan, String namaBarang, int jumlah, int harga, String metodePembayaran) {
        this.idPemasukan = idPemasukan;
        this.namaBarang = namaBarang;
        this.jumlah = jumlah;
        this.harga = harga;
        this.metodePembayaran = metodePembayaran;
    }

    public int getIdPemasukan() {
        return idPemasukan;
    }

    public void setIdPemasukan(int idPemasukan) {
        this.idPemasukan = idPemasukan;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }
}
