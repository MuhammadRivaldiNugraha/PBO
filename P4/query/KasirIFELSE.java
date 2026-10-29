package TugasP4;

import java.util.Scanner;

public class KasirIFELSE {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String member;
        double belanja, uangBayar;
        double diskon = 0;
        double totalBayar, kembalian;

        System.out.print("Memiliki kartu member? (ya/tidak): ");
        member = input.nextLine();

        System.out.print("Masukkan total belanja: Rp");
        belanja = input.nextDouble();

        if (member.equalsIgnoreCase("ya")) {
            if (belanja > 500000) {
                diskon = 50000;
            } else if (belanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (belanja > 100000) {
                diskon = 10000;
            }
        }

        totalBayar = belanja - diskon;

        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total yang harus dibayar: Rp"
                + totalBayar);

        System.out.print("Masukkan uang pembayaran: Rp");
        uangBayar = input.nextDouble();

        if (uangBayar >= totalBayar) {
            kembalian = uangBayar - totalBayar;
            System.out.println("Kembalian: Rp" + kembalian);
        } else {
            System.out.println("Uang pembayaran kurang: Rp"
                    + (totalBayar - uangBayar));
        }
    }
}
