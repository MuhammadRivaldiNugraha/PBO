import java.util.Arrays;
import java.util.Scanner;

public class Nomor3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah elemen harus lebih dari 0.");
            input.close();
            return;
        }

        int[] angka = new int[jumlah];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan angka indeks ke-" + i + ": ");
            angka[i] = input.nextInt();
        }

        int terbesar = angka[0];
        int terkecil = angka[0];
        int indeksTerbesar = 0;
        int indeksTerkecil = 0;
        int total = 0;
        int jumlahGanjil = 0;
        int jumlahGenap = 0;

        for (int i = 0; i < angka.length; i++) {
            total += angka[i];

            if (angka[i] > terbesar) {
                terbesar = angka[i];
                indeksTerbesar = i;
            }

            if (angka[i] < terkecil) {
                terkecil = angka[i];
                indeksTerkecil = i;
            }

            if (angka[i] % 2 == 0) {
                jumlahGenap += angka[i];
            } else {
                jumlahGanjil += angka[i];
            }
        }

        double rataRata = (double) total / angka.length;

        System.out.println("Data array: " + Arrays.toString(angka));
        System.out.println("Nilai terbesar: " + terbesar + ", indeks: " + indeksTerbesar);
        System.out.println("Nilai terkecil: " + terkecil + ", indeks: " + indeksTerkecil);
        System.out.println("Jumlah semua elemen: " + total);
        System.out.println("Rata-rata: " + rataRata);
        System.out.println("Jumlah elemen ganjil: " + jumlahGanjil);
        System.out.println("Jumlah elemen genap: " + jumlahGenap);
        System.out.println("Hasil penjumlahan elemen ganjil bernilai "
                + (jumlahGanjil % 2 == 0 ? "genap" : "ganjil"));
        System.out.println("Hasil penjumlahan elemen genap bernilai "
                + (jumlahGenap % 2 == 0 ? "genap" : "ganjil"));

        Arrays.sort(angka);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(angka));

        input.close();
    }
}
