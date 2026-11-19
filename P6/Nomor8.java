import java.util.Scanner;

class ThreadAnak extends Thread {
    private int nomor;

    public ThreadAnak(int nomor) {
        this.nomor = nomor;
    }

    @Override
    public void run() {
        System.out.println("Thread anak ke-" + nomor + " sedang berjalan.");
    }
}

public class Nomor8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread anak: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah thread harus lebih dari 0.");
            input.close();
            return;
        }

        ThreadAnak[] daftarThread = new ThreadAnak[jumlah];

        for (int i = 0; i < jumlah; i++) {
            daftarThread[i] = new ThreadAnak(i + 1);
            daftarThread[i].start();
        }

        input.close();
    }
}
