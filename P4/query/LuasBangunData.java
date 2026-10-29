package TugasP4;
import java.util.Scanner;

public class LuasBangunData {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pilihan;
        double sisi, alas, tinggi, jariJari;
        double sisiAtas, sisiBawah;
        double diagonal1, diagonal2;
        double luas;

        System.out.println("=== MENU LUAS BANGUN DATAR ===");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Segitiga");
        System.out.println("3. Luas Lingkaran");
        System.out.println("4. Luas Trapesium");
        System.out.println("5. Luas Layang-layang");

        System.out.print("Pilih menu (1-5): ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan panjang sisi: ");
                sisi = input.nextDouble();

                luas = sisi * sisi;

                System.out.println("Luas Persegi = " + luas);
                break;

            case 2:
                System.out.print("Masukkan alas: ");
                alas = input.nextDouble();

                System.out.print("Masukkan tinggi: ");
                tinggi = input.nextDouble();

                luas = 0.5 * alas * tinggi;

                System.out.println("Luas Segitiga = " + luas);
                break;

            case 3:
                System.out.print("Masukkan jari-jari: ");
                jariJari = input.nextDouble();

                luas = 3.14 * jariJari * jariJari;

                System.out.println("Luas Lingkaran = " + luas);
                break;

            case 4:
                System.out.print("Masukkan sisi atas: ");
                sisiAtas = input.nextDouble();

                System.out.print("Masukkan sisi bawah: ");
                sisiBawah = input.nextDouble();

                System.out.print("Masukkan tinggi: ");
                tinggi = input.nextDouble();

                luas = 0.5 * (sisiAtas + sisiBawah)
                        * tinggi;

                System.out.println("Luas Trapesium = " + luas);
                break;

            case 5:
                System.out.print("Masukkan diagonal 1: ");
                diagonal1 = input.nextDouble();

                System.out.print("Masukkan diagonal 2: ");
                diagonal2 = input.nextDouble();

                luas = 0.5 * diagonal1 * diagonal2;

                System.out.println("Luas Layang-layang = "
                        + luas);
                break;

            default:
                System.out.println("Pilihan tidak valid");
        }
    }
}
