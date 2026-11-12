import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyak angka: ");
        int jumlah = input.nextInt();

        int angka = 1;
        int total = 0;

        for (int i = 1; i <= jumlah; i++) {
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }

        System.out.println("\nTotal penjumlahan: " + total);
    }
}