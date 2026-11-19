import java.util.Scanner;

public class Nomor5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();

        if (baris <= 0 || kolom <= 0) {
            System.out.println("Baris dan kolom harus lebih dari 0.");
            input.close();
            return;
        }

        int[][] angka = new int[baris][kolom];

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Masukkan nilai [" + i + "][" + j + "]: ");
                angka[i][j] = input.nextInt();
            }
        }

        System.out.println("Matriks:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(angka[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Jumlah setiap baris:");
        for (int i = 0; i < baris; i++) {
            int totalBaris = 0;
            for (int j = 0; j < kolom; j++) {
                totalBaris += angka[i][j];
            }
            System.out.println("Baris " + (i + 1) + " = " + totalBaris);
        }

        System.out.println("Jumlah setiap kolom:");
        for (int j = 0; j < kolom; j++) {
            int totalKolom = 0;
            for (int i = 0; i < baris; i++) {
                totalKolom += angka[i][j];
            }
            System.out.println("Kolom " + (j + 1) + " = " + totalKolom);
        }

        input.close();
    }
}
