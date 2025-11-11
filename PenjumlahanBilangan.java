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
public class PenjumlahanBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            System.out.println("--Program Penjumlahan--");
            System.out.print("Masukkan Jumlah Bilangan: ");
        int n = input.nextInt();
        double[] bil;
        double total = 0;
        bil = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan bilangan ke-" + (i+1)+ ": ");
            bil[i] = input.nextDouble();
        }
        for (int i = 0; i < n; i++) {
            total += bil[i];
        }
        double rataRata = total/n;
        System.out.println("Total Jumlah Bilangan: " + total);
        System.out.println("Rata rata total Jumlah Bilangan: " + rataRata);
    }
}
