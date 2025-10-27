/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajementkaryawankopisenja;

/**
 *
 * @author Acer-GK
 */
public class PegawaiTetap extends Pegawai {
    private double gajiBulanan;
    private double tunjanganMakan;

    public PegawaiTetap(String nama, String idPegawai, String jabatan, double gajiBulanan, double tunjanganMakan) {
        super(nama, idPegawai, jabatan);
        this.gajiBulanan = gajiBulanan;
        this.tunjanganMakan = tunjanganMakan;
    }

    @Override
    public double hitungGaji() {
        return gajiBulanan + tunjanganMakan;
    }
}
