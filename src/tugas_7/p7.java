/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas_7;

/**
 *
 * @author muham
 */
import java.util.Scanner;

class MahasiswaData {
    String nama;
    String npm;
    String kelas;

    MahasiswaData(String nama, String npm, String kelas) {
        this.nama = nama;   // penggunaan this
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class p7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama  : ");
        String nama = sc.nextLine();
        System.out.print("NPM   : ");
        String npm = sc.nextLine();
        System.out.print("Kelas : ");
        String kelas = sc.nextLine();

        MahasiswaData mhs = new MahasiswaData(nama, npm, kelas);
        mhs.tampil();
    }
}