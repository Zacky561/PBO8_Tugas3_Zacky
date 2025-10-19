import java.io.*;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) throws IOException {
        
        // Menggunakan Scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Input dengan Scanner ===");
        System.out.print("Masukkan nama: ");
        String nama1 = sc.nextLine();
        System.out.print("Masukkan umur: ");
        int umur1 = sc.nextInt();
        System.out.println("Nama: " + nama1 + ", Umur: " + umur1);
        
        // Menggunakan BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("\n=== Input dengan BufferedReader ===");
        System.out.print("Masukkan nama: ");
        String nama2 = br.readLine();
        System.out.print("Masukkan umur: ");
        int umur2 = Integer.parseInt(br.readLine());
        System.out.println("Nama: " + nama2 + ", Umur: " + umur2);
    }
}