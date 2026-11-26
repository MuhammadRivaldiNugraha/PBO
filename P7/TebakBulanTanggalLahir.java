import java.util.Scanner;

public class TebakBulanTanggalLahir {
    // Mengubah bulan dan tanggal menjadi satu rangkaian angka.
    static int tebakTanggalLahir(int bulan, int tanggal) {
        return ((bulan * 2 + 5) * 50) + tanggal - 250;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan bulan lahir dalam angka (1-12).");
        System.out.print("Bulan lahir: ");
        int bulan = input.nextInt();

        System.out.print("Tanggal lahir: ");
        int tanggal = input.nextInt();

        if (bulan < 1 || bulan > 12 || tanggal < 1 || tanggal > 31) {
            System.out.println("Input bulan atau tanggal tidak valid.");
        } else {
            int hasil = tebakTanggalLahir(bulan, tanggal);
            System.out.println("Hasil akhir: " + hasil);
            System.out.println("(Contoh Januari tanggal 14 menghasilkan 114.)");
        }

        input.close();
    }
}