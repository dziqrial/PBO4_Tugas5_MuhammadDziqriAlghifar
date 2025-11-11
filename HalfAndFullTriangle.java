
package TugasP5;

import java.util.Scanner;

public class HalfAndFullTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan tinggi segitiga: ");
        int tinggi = input.nextInt();
        System.out.println("Half Triangle");
        for (int i = 1; i <= tinggi; i++) {
            for (int spasi = tinggi - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }

            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }

            System.out.println(); 
        }
        System.out.println();
        System.out.println("Full Triangle");
         // Bagian atas segitiga
        for (int i = 1; i <= tinggi; i++) {
            for (int spasi = tinggi - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Bagian bawah segitiga
        for (int i = tinggi - 1; i >= 1; i--) {
            for (int spasi = tinggi - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}