package TugasP4;
import java.util.Scanner;

public class Salesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double penjualan;
        double uangJasa = 0;
        double komisi = 0;
        double pendapatan;

        System.out.print("Masukkan total penjualan: Rp");
        penjualan = input.nextDouble();

        if (penjualan <= 2000000) {
            uangJasa = 100000;
            komisi = penjualan * 0.10;
        } else if (penjualan <= 5000000) {
            uangJasa = 200000;
            komisi = penjualan * 0.15;
        } else {
            uangJasa = 300000;
            komisi = penjualan * 0.20;
        }

        pendapatan = uangJasa + komisi;

        System.out.println("\n=== PENDAPATAN SALESMAN ===");
        System.out.println("Penjualan: Rp" + penjualan);
        System.out.println("Uang Jasa: Rp" + uangJasa);
        System.out.println("Komisi: Rp" + komisi);
        System.out.println("Total Pendapatan: Rp" + pendapatan);
    }
}
