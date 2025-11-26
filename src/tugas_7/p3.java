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

public class p3 {

    static int hitungKodeLahir(int bulan, int tanggal) {
        return (bulan * 100) + tanggal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = sc.nextInt();
        System.out.print("Masukkan tanggal lahir: ");
        int tanggal = sc.nextInt();

        System.out.println("Hasil akhirnya adalah: " +
                hitungKodeLahir(bulan, tanggal));
    }
}