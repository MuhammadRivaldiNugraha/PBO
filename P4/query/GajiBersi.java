package TugasP4;

import java.util.Scanner;

public class GajiBersi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nik, nama;
        int kode, jumlahAnak;
        double gajiPokok = 0;
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;
        double totalTunjangan, gajiBersih;

        System.out.print("Masukkan NIK: ");
        nik = input.nextLine();

        System.out.print("Masukkan nama: ");
        nama = input.nextLine();

        System.out.print("Masukkan kode golongan (1-4): ");
        kode = input.nextInt();

        System.out.print("Masukkan jumlah anak: ");
        jumlahAnak = input.nextInt();

        switch (kode) {
            case 1:
                gajiPokok = 1200000;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 750000;
                break;
            case 4:
                gajiPokok = 2000000;
                break;
            default:
                System.out.println("Kode golongan tidak valid");
                return;
        }

        if (kode == 1 || kode == 4) {
            tunjanganPasangan = gajiPokok * 0.10;
        }

        if (kode == 4) {
            tunjanganAnak = gajiPokok * 0.05 * jumlahAnak;
        }

        totalTunjangan = tunjanganPasangan + tunjanganAnak;
        gajiBersih = gajiPokok + totalTunjangan;

        System.out.println("\n=== DATA GAJI KARYAWAN ===");
        System.out.println("NIK: " + nik);
        System.out.println("Nama: " + nama);
        System.out.println("Gaji Pokok: Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan: Rp"
                + tunjanganPasangan);
        System.out.println("Tunjangan Anak: Rp"
                + tunjanganAnak);
        System.out.println("Total Tunjangan: Rp"
                + totalTunjangan);
        System.out.println("Gaji Bersih: Rp" + gajiBersih);
    }
}
