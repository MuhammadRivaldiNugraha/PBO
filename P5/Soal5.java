public class Soal5 {
    public static void main(String[] args) {

        System.out.println("HALF TRIANGLE");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nFULL TRIANGLE");

        int[] bintang = {1, 3, 5, 3, 1};

        for (int i = 0; i < 5; i++) {
            int spasi = (5 - bintang[i]) / 2;

            for (int j = 0; j < spasi; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < bintang[i]; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}