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
class civitas {
    String nama;
    String status;

    civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampil() {
        System.out.println(nama + " adalah " + status + " Fakultas Teknik");
    }
}

class Dosen extends civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}

class Mahasiswa extends civitas {
    Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

class Staff extends civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class p6 {
    public static void main(String[] args) {
        Dosen d = new Dosen("Pak Brian");
        Mahasiswa m = new Mahasiswa("Johnwick");
        Staff s = new Staff("Bu Clover");

        d.tampil();
        m.tampil();
        s.tampil();
    }
}