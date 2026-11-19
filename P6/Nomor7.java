class ThreadSaya extends Thread {
    @Override
    public void run() {
        System.out.println("Thread anak sedang berjalan.");
    }
}

public class Nomor7 {
    public static void main(String[] args) {
        ThreadSaya threadAnak = new ThreadSaya();
        threadAnak.start();

        System.out.println("Thread utama sedang berjalan.");
    }
}
