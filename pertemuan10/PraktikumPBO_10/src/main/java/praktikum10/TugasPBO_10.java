/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum10;

/**
 *
 * @author Dany
 */
// Kelas Main untuk pengujian Tugas Modul 10
public class TugasPBO_10{
    public static void main(String[] args) {
        // Membuat objek Elektronik dan Makanan menggunakan referensi interface Pembayaran
        Pembayaran elektronik = new Elektronik();
        Pembayaran makanan = new Makanan();

        double hargaElektronik = 5000000;
        double hargaMakanan = 50000;

        // Menghitung nominal pajak
        double pajakElektronik = elektronik.hitungPajak(hargaElektronik);
        double pajakMakanan = makanan.hitungPajak(hargaMakanan);

        // Menampilkan hasil
        System.out.println("=== SISTEM PEMBAYARAN TOKO ===");
        System.out.println("Produk: Elektronik");
        System.out.println("Harga Barang: Rp " + hargaElektronik);
        System.out.println("Pajak (10%): Rp " + pajakElektronik);
        System.out.println("Total Bayar: Rp " + (hargaElektronik + pajakElektronik));

        System.out.println();

        System.out.println("Produk: Makanan");
        System.out.println("Harga Barang: Rp " + hargaMakanan);
        System.out.println("Pajak (5%): Rp " + pajakMakanan);
        System.out.println("Total Bayar: Rp " + (hargaMakanan + pajakMakanan));
    }
}
