package SelisihWaktu;
import java.time.LocalTime;
import java.time.Duration;
public class selisihwaktu {

    public static void main(String[] args) {
        
        LocalTime waktu1 = LocalTime.of(12, 30, 00);

        
        LocalTime waktu2 = LocalTime.of(15, 00, 00);

        System.out.println("Waktu Pertama: " + waktu1);
        System.out.println("Waktu Kedua: " + waktu2);

        
        Duration selisih = Duration.between(waktu1, waktu2).abs();

        
        long totalDetik = selisih.getSeconds();
        
        long jam = totalDetik / 3600;
        long sisaDetikSetelahJam = totalDetik % 3600;
        long menit = sisaDetikSetelahJam / 60;
        long detik = sisaDetikSetelahJam % 60;

        System.out.println("\nSelisih Waktu:");
        System.out.println(jam + " jam, " + menit + " menit, " + detik + " detik");
      
       
    }
    
}