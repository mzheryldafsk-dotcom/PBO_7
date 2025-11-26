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

public class p2 {

    static int hitungKeliling(int p, int l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = sc.nextInt();
        System.out.print("Masukkan lebar: ");
        int l = sc.nextInt();

        System.out.println("Keliling = " + hitungKeliling(p, l));
    }
}