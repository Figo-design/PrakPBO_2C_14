package id.ac.polinema.frontend;

import id.ac.polinema.backend.*;

public class TestBackend {
    public static void main(String[] args) {
        User user1 = new User("Budi Santoso", "budi.test@example.com", "rahasia1",
                "081234567890", "CUSTOMER", "Jl. Merdeka No. 1, Malang");
        User user2 = new User("Siti Aminah", "siti.test@example.com", "rahasia2",
                "081298765432", "ADMIN", null);
        User user3 = new User("Andi Hapus", "andi.test@example.com", "rahasia3",
                "081200000000", "CUSTOMER", null);

        // test insert
        user1.save();
        user2.save();
        user3.save();

        // test update
        user2.setNoHp("081311112222");
        user2.save();

        // test delete
        user3.delete();

        // test select all
        for (User u : new User().getAll()) {
            System.out.println("ID: " + u.getIdUser() + ", Nama: " + u.getNama()
                    + ", Email: " + u.getEmail() + ", Role: " + u.getRole()
                    + ", HP: " + u.getNoHp());
        }

        // test search
        for (User u : new User().search("siti")) {
            System.out.println("Hasil cari: " + u.getNama() + " (" + u.getEmail() + ")");
        }

        // test login
        User berhasil = new User().login("budi.test@example.com", "rahasia1");
        System.out.println("Login benar : " + (berhasil.getIdUser() != 0
                ? "berhasil, role " + berhasil.getRole() : "gagal"));

        User gagal = new User().login("budi.test@example.com", "salah");
        System.out.println("Login salah : " + (gagal.getIdUser() != 0 ? "berhasil" : "gagal"));

        // bersihkan data uji supaya TestBackend bisa dijalankan ulang
        user1.delete();
        user2.delete();
    }
}
