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
class SumpahPemuda {

    SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    void tampilLanjutan() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class p4 {
    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda();
        sp.tampilLanjutan();
    }
}