public class SumpahPemuda {
    // Constructor dijalankan saat object dibuat.
    SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    // Method untuk menampilkan kalimat lanjutan.
    void tampilkanLanjutan() {
        System.out.println("mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {
        SumpahPemuda teks = new SumpahPemuda();
        teks.tampilkanLanjutan();
    }
}