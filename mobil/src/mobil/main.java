/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mobil;

public class main {
    public static void main(String[] args) {
        
        Mobil mobil1 = new Mobil();
        mobil1.merk = "Ford";
        mobil1.model = "Ford Mustang";
        mobil1.tahunPembuatan = 2022;

        // 3. Buat objek kedua
        Mobil mobil2 = new Mobil();
        mobil2.merk = "Ferrari";
        mobil2.model = "Ferrari F8 Spider ";
        mobil2.tahunPembuatan = 2024;

        // Tampilkan informasi kedua mobil
        mobil1.infoMobil();
        mobil2.infoMobil();
    }
}