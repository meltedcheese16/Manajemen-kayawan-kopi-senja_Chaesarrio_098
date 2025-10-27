/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.manajementkaryawankopisenja;
import java.util.ArrayList;
/**
 *
 * @author Acer-GK
 */


public class ManajemenKopiSenja {
    public static void main(String[] args) {
        ArrayList<Pegawai> daftarPegawai = new ArrayList<>();

        daftarPegawai.add(new PegawaiTetap("Rina", "T001", "Barista Senior", 4000000, 500000));
        daftarPegawai.add(new PegawaiMagang("Doni", "M002", "Asisten Barista", 110, 20000));
        daftarPegawai.add(new PegawaiMagang("Lia", "M003", "Kasir Magang", 85, 18000));

        System.out.println("☕=== LAPORAN GAJI PEGAWAI UMKM KOPI SENJA ===☕");
        for (Pegawai p : daftarPegawai) {
            System.out.println("Nama Pegawai : " + p.getNama());
            System.out.println("ID Pegawai   : " + p.getIdPegawai());
            System.out.println("Jabatan      : " + p.getJabatan());
            System.out.println("Total Gaji   : Rp " + p.hitungGaji());
            System.out.println("----------------------------------------------");
        }
    }
}

