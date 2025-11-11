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
public class TentukanBilTerbesarDanTerkecil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double bilTerbesar, bilTerkecil;
        double[] bil;
    
        System.out.println("Masukkan Banyak Bilangan: ");
        int n = input.nextInt();
        bil = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Masukkan Bilangan ke-" + (i+1)+": ");
            bil[i] = input.nextDouble();
        }
        bilTerbesar = bil[0];
        bilTerkecil = bil[0];
        
        for (int i = 0; i < n; i++) {
            if (bil[i] > bilTerbesar) {
                bilTerbesar = bil[i];
            }
            if (bil[i] < bilTerkecil) {
                bilTerkecil = bil[i];
            }
        }
        
        System.out.println("Daftar Bilangan: ");
        for (int i = 0; i < n; i++) {
            System.out.println("Bilangan ke-" + (i+1) + ": " + bil[i]);
        }
        
        System.out.println("Bilangan Terbesar: " + bilTerbesar);
        System.out.println("Bilangan Terbesar: " + bilTerkecil);
    }
    
    
    
}
