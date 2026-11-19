import java.util.Scanner;

public class Nomor6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah bilangan: ");
        int jumlah;

        try {
            jumlah = Integer.parseInt(input.nextLine());
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0.");
                input.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Input jumlah harus berupa bilangan bulat.");
            input.close();
            return;
        }

        double[] angka = new double[jumlah];
        double total = 0;

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            try {
                angka[i] = Double.parseDouble(input.nextLine());
                total += angka[i];
            } catch (NumberFormatException e) {
                System.out.println("Input bukan bilangan. Ulangi.");
                i--;
            }
        }

        System.out.println("Rata-rata = " + total / jumlah);
        input.close();
    }
}
