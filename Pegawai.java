/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajementkaryawankopisenja;

/**
 *
 * @author Acer-GK
 */
public abstract class Pegawai {
    private String nama;
    private String idPegawai;
    private String jabatan;

    public Pegawai(String nama, String idPegawai, String jabatan) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.jabatan = jabatan;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    // Method abstrak yang akan dioverride oleh subclass
    public abstract double hitungGaji();
}

