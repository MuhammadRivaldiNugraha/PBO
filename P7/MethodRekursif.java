public class MethodRekursif {
    // Method ini memanggil dirinya sendiri.
    static void hitungMundur(int angka) {
        if (angka == 0) {
            System.out.println("Selesai!");
            return; // Kondisi dasar agar rekursi berhenti
        }

        System.out.println(angka);
        hitungMundur(angka - 1);
    }

    public static void main(String[] args) {
        hitungMundur(5);
    }
}