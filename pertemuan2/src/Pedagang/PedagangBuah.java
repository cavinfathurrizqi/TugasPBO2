/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pedagang;

/**
 *
 * @author LENOVO
 */
public class PedagangBuah extends manusia implements Pedagang, DriverOjol,pegawai {

    
    
public static void main(String[] args) {
        PedagangBuah pdg = new PedagangBuah("Dimas", 20);
        
        pdg.tampilkanData();
        pdg.Mempromosikan("Sosial Media");
        pdg.Menjual("Alpukat dan Nanas");
        pdg.MembuatPesanan("customer");
        pdg.bekerja("Sales");
        pdg.MembuatLaporan("Penjualan");
        pdg.JumahGaji(5000000);
        pdg.JenisKendaraan("Harley Davidson Sportster");
        pdg.ambilPenumpang("Terminal Joyoboyo");
        pdg.antarPenumpang("UINSA");
    
    }
    public PedagangBuah(String nama, int umur) {
        super(nama, umur); // panggil constructor Manusia
        
    }

  
    // Implementasi dari interface DriverOjek
    public void JenisKendaraan(String Merk){
        System.out.println(getNama() + " Memakai Kendaraan " + Merk);
    }
    
    public void ambilPenumpang(String lokasi) {
        System.out.println(getNama() + " mengambil penumpang di " + lokasi);
    }

   
    public void antarPenumpang(String tujuan) {
        System.out.println(getNama() + " mengantar penumpang ke " + tujuan);
    }

    public void tampilkanData() {
        perkenalan(); // dari class Manusia
    }

    
    public void Mempromosikan(String BentukPromosi) {
          System.out.println(getNama() + " Mempromosikan di " + BentukPromosi);
    }

    
    public void Menjual(String JenisProduk) {
          System.out.println(getNama() + "  Menjual Buah " + JenisProduk);
    }

   
    public void MembuatPesanan( String TujuanPesanan) {
        System.out.println(getNama() + "  Membuat Pesanan untuk " + TujuanPesanan);
    }

    
    public void bekerja(String jabatan) {
          System.out.println(getNama() + "  Menjabat sebagai " + jabatan);
    }

    
    public void MembuatLaporan(String jenislaporan) {
        System.out.println(getNama() + "  Membuat Laporan " + jenislaporan);
    }

    
    public void JumahGaji(int Gaji) {
    System.out.println(getNama() + " Mendapatkan Gaji sebesar " + Gaji);
    }

    
}

   
