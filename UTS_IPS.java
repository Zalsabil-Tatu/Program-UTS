/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package uts;
/**
 *
 * @author ASUS
 */

import java.util.Scanner;
import java.util.HashMap;

public class UTS_IPS {
    static double totalMutu = 0;
    static int totalSKS = 0;
    
    static HashMap<String, Double> nilaiBobot = new HashMap<>();
    
    
    public static void isiBobotNilai() {
        nilaiBobot.put("A", 4.0);
        nilaiBobot.put("A-", 3.7);
        nilaiBobot.put("B+", 3.3);
        nilaiBobot.put("B", 3.0);
        nilaiBobot.put("B-", 2.7);
        nilaiBobot.put("C+", 2.3);
        nilaiBobot.put("C", 2.0);
        nilaiBobot.put("D", 1.0);
        nilaiBobot.put("E", 0.0);  
    }
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        isiBobotNilai();
        
        String namaMK;
        String nilaiHuruf;
        int sksMK;
        double bobotNilai;
        
        try {
            System.out.print("Masukkan jumlah mata kuliah yg diambil: ");
            int jumlahMatkul = input.nextInt();
            input.nextLine();
            
            for (int i = 1; i <= jumlahMatkul; i++) {
                
                System.out.println("\n=== Data Mata Kuliah ke-" + i + "===");
                
                System.out.print("Nama Mata Kuliah : ");
                namaMK = input.nextLine();
                
                System.out.print("Jumlah SKS         : ");
                sksMK = input.nextInt();
                
                System.out.print("Nilai Huruf      : ");
                nilaiHuruf = input.next().toUpperCase();
                input.nextLine();
                
                if (nilaiBobot.containsKey(nilaiHuruf)) {
                    bobotNilai = nilaiBobot.get(nilaiHuruf);
                } else {
                    bobotNilai = 0.0;System.out.println("Nilai tidak valid, dianggap E");
                }
                
                double mutu = bobotNilai * sksMK;
                
                totalMutu += mutu;
                totalSKS += sksMK;
                
                System.out.println("Perhitungangan Mutu : " + bobotNilai + " x " + sksMK + " = " + mutu);  
            }
            
            double ips = totalMutu / totalSKS;
            
            System.out.println("\n===== HASIL PERHITUNGAN IPS =====");
            System.out.println("Total Nilai Mutu : " + totalMutu);
            System.out.println("Total SKS        : " + totalSKS);
            System.out.printf("IPS Semester      : %.2f\n", ips);
            System.out.println("===================================");
        } catch (Exception e) {
            System.out.println("Terjadi Kesalahan pada inputtanmu!");
        } 
    }   
}

  