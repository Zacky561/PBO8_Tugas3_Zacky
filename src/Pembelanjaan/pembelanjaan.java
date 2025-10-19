package Pembelanjaan;
import java.util.Scanner;

public class pembelanjaan {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = in.nextLine();

        System.out.print("Total Belanja: ");
        double totalBelanja = in.nextDouble();

        System.out.print("Diskon (%): ");
        double diskon = in.nextDouble();

        double total = totalBelanja - (totalBelanja * diskon / 100);

        System.out.print("Bayar: ");
        double bayar = in.nextDouble();

        double kembalian = bayar - total;

        System.out.println("Nama           : " + nama);
        System.out.println("Total Belanja  : " + totalBelanja);
        System.out.println("Diskon (%)     : " + diskon);
        System.out.println("Total          : " + total);
        System.out.println("Bayar          : " + bayar);
        System.out.println("Kembalian      : " + kembalian);
    }
}