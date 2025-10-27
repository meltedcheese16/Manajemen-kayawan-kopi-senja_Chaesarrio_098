/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajementkaryawankopisenja;

/**
 *
 * @author Acer-GK
 */
public class PegawaiMagang extends Pegawai {
    private int jamKerja;
    private double upahPerJam;

    public PegawaiMagang(String nama, String idPegawai, String jabatan, int jamKerja, double upahPerJam) {
        super(nama, idPegawai, jabatan);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji() {
        // Bonus kecil untuk magang jika kerja lebih dari 100 jam
        double total = jamKerja * upahPerJam;
        if (jamKerja > 100) {
            total += 150000;
        }
        return total;
    }
}