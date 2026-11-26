import java.util.Scanner;

class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    // Parameter constructor memiliki nama yang sama dengan atribut.
    DataMahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama : " + this.nama);
        System.out.println("NPM  : " + this.npm);
        System.out.println("Kelas: " + this.kelas);
    }
}

public class InputDataMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM: ");
        String npm = input.nextLine();

        System.out.print("Masukkan kelas: ");
        String kelas = input.nextLine();

        DataMahasiswa mahasiswa = new DataMahasiswa(nama, npm, kelas);
        mahasiswa.tampilkanData();

        input.close();
    }
}
