/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  aisya
 * Created: 26 Des 2026
 */

CREATE TABLE IF NOT EXISTS tabel_pemasukan (
    id_pemasukan INT AUTO_INCREMENT PRIMARY KEY,
    nama_barang VARCHAR(255) NOT NULL,
    jumlah INT NOT NULL,
    harga INT NOT NULL,
    metode_pembayaran VARCHAR(100) NOT NULL
);