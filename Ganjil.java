/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP5;

import java.util.Scanner;

/**
 *
 * @author Acer
 */
public class Ganjil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyak angka: ");
        int banyak = input.nextInt();
        int angka = 1;
        int total = 0;
        for (int i = 1; i <= banyak; i++) {
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }
        System.out.println();
        System.out.println("Total Penjumlahan: " + total);
    }
}
