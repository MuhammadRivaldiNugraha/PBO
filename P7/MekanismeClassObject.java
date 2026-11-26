// Class adalah cetakan atau rancangan untuk membuat object.
class Mahasiswa {
    String nama;
    String jurusan;

    void tampilkanData() {
        System.out.println("Nama    : " + nama);
        System.out.println("Jurusan : " + jurusan);
    }
}

public class MekanismeClassObject {
    public static void main(String[] args) {
        // Membuat object dari class Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa();

        // Mengisi atribut object
        mhs1.nama = "Valdi";
        mhs1.jurusan = "Informatika";

        // Memanggil method milik object
        mhs1.tampilkanData();
    }
}